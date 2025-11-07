package com.newton.production_stock.controllers;

import com.newton.production_stock.dto.ParentToChildRequest;
import com.newton.production_stock.dto.SaveRequest;
import com.newton.production_stock.dto.StockResponse;
import com.newton.production_stock.dto.ToRemoveForDeliverRequest;
import com.newton.production_stock.services.StockService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/production-stock")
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

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @Valid @RequestBody SaveRequest request) {
        stockService.update(id, request);
    }

    @PostMapping("/remove-for-deliver")
    public void removeForDeliver(@Valid @RequestBody ToRemoveForDeliverRequest request) {
        stockService.removeForDeliver(request);
    }

    @PostMapping("/convert-to-child")
    public void convert(@Valid @RequestBody ParentToChildRequest request) {
        stockService.convert(request);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        stockService.delete(id);
    }

}
