package com.newton.production_request.mappers;

import com.newton.production_request.dto.*;
import com.newton.production_request.entities.Request;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface RequestMapper {

    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "qty", source = "request.qty")
    @Mapping(target = "um", source = "request.um")
    @Mapping(target = "status", source = "request.status")
    @Mapping(target = "remarks", source = "request.remarks")
    @Mapping(target = "date", source = "request.date")
    RequestResponse toRequestResponse(Request request, Requester requester, Product product);

    @Mapping(target = "id", source = "request.id")
    @Mapping(target = "qty", source = "request.qty")
    @Mapping(target = "um", source = "request.um")
    @Mapping(target = "status", source = "request.status")
    @Mapping(target = "remarks", source = "request.remarks")
    @Mapping(target = "date", source = "request.date")
    MineRequestResponse toMineRequestResponse(Request request, Product product);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "orderDetailsId", source = "orderDetailsId")
    Request toRequest(SaveRequest saveRequest);

}
