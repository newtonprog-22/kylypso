package com.newton.inventory_stock.repositories;

import com.newton.inventory_stock.entities.Stock;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, Long> {
    List<Stock> findByProductIdAndUm(Long productId, String um);
}
