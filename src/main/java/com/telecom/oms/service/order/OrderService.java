package com.telecom.oms.service.order;

import com.telecom.oms.domain.entity.*;
import com.telecom.oms.domain.repository.*;
import com.telecom.oms.dto.mapper.OrderMapper;
import com.telecom.oms.dto.request.OrderRequest;
import com.telecom.oms.dto.response.OrderResponse;
import com.telecom.oms.messaging.publisher.OrderEventPublisher;
import com.telecom.oms.service.validation.ValidationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final RequestRepository requestRepository;
    private final ProductRepository productRepository;
    private final OperationRepository operationRepository;
    private final ChannelRepository channelRepository;
    private final FlowRepository flowRepository;
    
    private final ValidationService validationService;
    private final OrderEventPublisher orderEventPublisher;
    private final OrderMapper orderMapper;

    public OrderService(RequestRepository requestRepository, ProductRepository productRepository, 
                       OperationRepository operationRepository, ChannelRepository channelRepository, 
                       FlowRepository flowRepository, ValidationService validationService, 
                       OrderEventPublisher orderEventPublisher, OrderMapper orderMapper) {
        this.requestRepository = requestRepository;
        this.productRepository = productRepository;
        this.operationRepository = operationRepository;
        this.channelRepository = channelRepository;
        this.flowRepository = flowRepository;
        this.validationService = validationService;
        this.orderEventPublisher = orderEventPublisher;
        this.orderMapper = orderMapper;
    }

    @Transactional
    public OrderResponse createOrder(OrderRequest orderRequest) {
        log.info("Creating order for party: {}", orderRequest.getPartyId());

        Product product = productRepository.findById(orderRequest.getProductCode())
                .orElseThrow(() -> new RuntimeException("Product not found: " + orderRequest.getProductCode()));
        
        Operation operation = operationRepository.findById(orderRequest.getOperation())
                .orElseThrow(() -> new RuntimeException("Operation not found: " + orderRequest.getOperation()));
        
        Channel channel = channelRepository.findById(orderRequest.getChannel())
                .orElseThrow(() -> new RuntimeException("Channel not found: " + orderRequest.getChannel()));

        Flow flow = flowRepository.findByProductAndOperationAndChannel(
                product, operation, channel)
                .orElseThrow(() -> new RuntimeException("No flow configured for this criteria"));

        validationService.validateCustomer(orderRequest.getPartyId());

        Request request = new Request();
        String requestId = "REQ_" + LocalDateTime.now().getYear() + "_" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        
        // Add to MDC for logging
        org.slf4j.MDC.put("requestId", requestId); 
        log.info("Generated Request ID: {}", requestId);
        
        try {
            request.setRequestId(requestId);
            request.setPartyId(orderRequest.getPartyId());
            request.setStatus("PENDING");
            request.setCurrentState("START");
            request.setFlow(flow);
            request.setProcessCode(flow.getProcessCode());
            request.setOperation(operation);
            request.setChannel(channel);
            
            // Persist the full incoming request payload
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            java.util.Map<String, Object> fullPayload = mapper.convertValue(orderRequest, java.util.Map.class);
            request.setRequestPayload(fullPayload);
            
            requestRepository.save(request);

            org.springframework.transaction.support.TransactionSynchronizationManager.registerSynchronization(
                new org.springframework.transaction.support.TransactionSynchronization() {
                    @Override
                    public void afterCommit() {
                         orderEventPublisher.publishProcessingEvent(requestId);
                    }
                }
            );

            return OrderResponse.builder()
                    .requestId(requestId)
                    .status("PENDING")
                    .message("Order submitted successfully")
                    .estimatedCompletionTime(LocalDateTime.now().plusHours(24).toString())
                    .build();
        } finally {
            // Clear MDC after request processing (or at least this synchronous part)
            org.slf4j.MDC.clear();
        }
    }
    
    public Request getOrder(String requestId) {
        return requestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + requestId));
    }
}
