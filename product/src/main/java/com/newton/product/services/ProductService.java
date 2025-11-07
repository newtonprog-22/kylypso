package com.newton.product.services;

import com.newton.product.dto.ProductRequest;
import com.newton.product.dto.ProductResponse;
import com.newton.product.entities.Product;
import com.newton.product.mappers.ProductMapper;
import com.newton.product.repositories.ProductRepository;
import com.newton.product.specifications.ProductSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductResponse> getAll() {
        return  productRepository.findAll()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getAllParents() {
        return  productRepository.findByParentIsNull()
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> getChilds(Long parentId) {
        return  productRepository.findByParent_Id(parentId)
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Optional<ProductResponse> findById(Long id) {
        return  productRepository.findById(id)
                .map(productMapper::toProductResponse);
    }

    @Transactional(readOnly = true)
    public List<ProductResponse> findByIds(List<Long> ids) {
        return  productRepository.findByIds(ids)
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public Page<ProductResponse> getAll(String search, int page, int size) {
        return productRepository.findAll(
                ProductSpecifications.search(search),
                        PageRequest.of(page, size)
                )
                .map(productMapper::toProductResponse);
    }

    @Transactional
    public void save(ProductRequest  productRequest) {
        productRepository.save(productMapper.toProduct(productRequest));
    }

    @Transactional
    public void update(Long id, ProductRequest  productRequest) {
        Product product = productMapper.toProduct(productRequest);
        product.setId(id);
        productRepository.save(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }

}
