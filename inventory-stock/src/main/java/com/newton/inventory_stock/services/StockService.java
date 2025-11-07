package com.newton.inventory_stock.services;

import com.newton.inventory_stock.clients.ProductClient;
import com.newton.inventory_stock.dto.Product;
import com.newton.inventory_stock.dto.SaveRequest;
import com.newton.inventory_stock.dto.StockResponse;
import com.newton.inventory_stock.dto.ToRemoveForDispatchRequest;
import com.newton.inventory_stock.entities.Stock;
import com.newton.inventory_stock.mappers.StockMapper;
import com.newton.inventory_stock.repositories.StockRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockRepository stockRepository;
    private final ProductClient productClient;
    private final StockMapper stockMapper;

    @Transactional(readOnly = true)
    public Page<StockResponse> getAll(int page, int size) {
        Page<Stock> stocks = stockRepository.findAll(PageRequest.of(page, size));

        List<Long> productIds = stocks.map(Stock::getProductId).stream().distinct().toList();
        Map<Long, Product> productMap = productClient.findByIds(productIds)
                        .stream().collect(Collectors.toMap(Product::id, Function.identity()));

        return stocks.map(stock -> {
            Product product = productMap.get(stock.getProductId());
            return stockMapper.toStockResponse(stock, product);
        });
    }

    @Transactional(readOnly = true)
    public List<StockResponse> getByProduct(Long productId, String um) {
        List<Stock> stocks = stockRepository.findByProductIdAndUm(productId, um);

        List<Long> productIds = stocks.stream().map(Stock::getProductId).distinct().toList();
        Map<Long, Product> productMap = productClient.findByIds(productIds)
                .stream().collect(Collectors.toMap(Product::id, Function.identity()));

        return stocks.stream().map(stock ->
                stockMapper.toStockResponse(stock, productMap.get(stock.getProductId()))
        ).toList();
    }

    @Transactional
    public void save(SaveRequest saveRequest) {
        productClient.findById(saveRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        stockRepository.save(stockMapper.toStock(saveRequest));
    }

    @Transactional
    public void update(Long id, SaveRequest saveRequest) {
        productClient.findById(saveRequest.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Stock stock = stockMapper.toStock(saveRequest);
        stock.setId(id);

        stockRepository.save(stock);
    }

    @Transactional
    public void delete(Long id) {
        stockRepository.deleteById(id);
    }

    @Transactional
    public void removeForDeliver(@Valid ToRemoveForDispatchRequest request) {
        Map<Long, Double> qtyToRemoveMap = request
                .getStocks()
                .stream()
                .collect(Collectors.toMap(
                        ToRemoveForDispatchRequest.Stock::getId,
                        stock -> Double.parseDouble(stock.getQty())
                ));

        List<Stock> stocks = stockRepository.findAllById(qtyToRemoveMap.keySet());

        stocks.forEach(stock -> {
            double currentQty = Double.parseDouble(stock.getQty());
            double removeQty = qtyToRemoveMap.getOrDefault(stock.getId(), 0.0);
            stock.setQty(String.valueOf(currentQty - removeQty));
        });

        stockRepository.saveAll(stocks);
    }

}
