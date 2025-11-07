package com.newton.product.repositories;

import com.newton.product.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {

    @Query("select p from Product p where p.id in :ids")
    List<Product> findByIds(@Param("ids") List<Long> ids);

    List<Product> findByParentIsNull();

    List<Product> findByParent_Id(Long parentId);

}
