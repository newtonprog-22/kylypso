package com.newton.product.controllers;

import com.newton.product.dto.ProductRequest;
import com.newton.product.dto.ProductResponse;
import com.newton.product.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/product")
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public List<ProductResponse> all() {
        return productService.getAll();
    }

    @GetMapping("/parents")
    public List<ProductResponse> allParents() {
        return productService.getAllParents();
    }

    @GetMapping("/childs/{parentId}")
    public List<ProductResponse> getChilds(@PathVariable("parentId") Long parentId) {
        return productService.getChilds(parentId);
    }

    @GetMapping("/{id}")
    public Optional<ProductResponse> findById(@PathVariable Long id) {
        return productService.findById(id);
    }

    @PostMapping("/find-by-ids")
    public List<ProductResponse> findById(@RequestBody List<Long> ids) {
        return productService.findByIds(ids);
    }

    @GetMapping("/paginated")
    public Page<ProductResponse> paginated(
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return productService.getAll(search, page, size);
    }

    @PostMapping
    public void save(@Valid @RequestBody ProductRequest productRequest) {
        productService.save(productRequest);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody ProductRequest productRequest) {
        productService.update(id, productRequest);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productService.delete(id);
    }

}
