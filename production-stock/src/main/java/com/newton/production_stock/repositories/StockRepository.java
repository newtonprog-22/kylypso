package com.newton.production_stock.repositories;

import com.newton.production_stock.dto.Product;
import com.newton.production_stock.entities.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Long> {

    List<Stock> findByProductIdAndUm(Long productId, String um);

}
