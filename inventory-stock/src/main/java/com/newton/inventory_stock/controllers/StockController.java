package com.newton.inventory_stock.controllers;

import com.newton.inventory_stock.dto.SaveRequest;
import com.newton.inventory_stock.dto.StockResponse;
import com.newton.inventory_stock.dto.ToRemoveForDispatchRequest;
import com.newton.inventory_stock.services.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/inventory-stock")
public class StockController {

    private final StockService stockService;

    @GetMapping
    public Page<StockResponse> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return stockService.getAll(page, size);
    }

    @GetMapping("/get-by-product/{productId}")
    public List<StockResponse> getByProduct(@PathVariable Long productId, @RequestParam String um) {
        return stockService.getByProduct(productId, um);
    }

    @PostMapping
    public void save(@Valid @RequestBody SaveRequest request) {
        stockService.save(request);
    }

    @PostMapping("/remove-for-dispatch")
    public void removeForDispatch(@Valid @RequestBody ToRemoveForDispatchRequest request) {
        stockService.removeForDeliver(request);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody SaveRequest request) {
        stockService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        stockService.delete(id);
    }

}
