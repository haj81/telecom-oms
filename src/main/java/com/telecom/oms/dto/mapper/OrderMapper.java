package com.telecom.oms.dto.mapper;

import com.telecom.oms.domain.entity.Request;
import com.telecom.oms.dto.request.OrderRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    
    @Mapping(source = "flow.product.productCode", target = "productCode")
    @Mapping(source = "operation.operationCode", target = "operation")
    @Mapping(source = "channel.channelCode", target = "channel")
    @Mapping(source = "requestPayload", target = "payload")
    OrderRequest toDto(Request entity);
}
