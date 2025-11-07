package com.newton.production_stock.mappers;

import com.newton.production_stock.dto.Product;
import com.newton.production_stock.dto.SaveRequest;
import com.newton.production_stock.dto.StockResponse;
import com.newton.production_stock.entities.Stock;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StockMapper {

    @Mapping(target = "product", source = "product")
    @Mapping(target = "id", source = "stock.id")
    @Mapping(target = "qty", source = "stock.qty")
    @Mapping(target = "um", source = "stock.um")
    @Mapping(target = "expiryDate", source = "stock.expiryDate")
    @Mapping(target = "batchNo", source = "stock.batchNo")
    @Mapping(target = "materialNo", source = "stock.materialNo")
    StockResponse toStockResponse(Stock stock, Product product);

    Stock toStock(SaveRequest request);

}
