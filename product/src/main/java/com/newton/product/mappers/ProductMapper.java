package com.newton.product.mappers;

import com.newton.product.dto.ProductRequest;
import com.newton.product.dto.ProductResponse;
import com.newton.product.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "parentId", source = "parentId")
    ProductResponse toProductResponse(Product product);

    @Mapping(target = "parent", source = "parentId", qualifiedByName = "mapParentIdToProduct")
    Product toProduct(ProductRequest request);

    @Named("mapParentIdToProduct")
    default Product mapParentIdToProduct(Long parentId) {
        return parentId == null
                ? null
                : Product.builder()
                    .id(parentId)
                    .build();
    }

}
