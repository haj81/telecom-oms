package com.telecom.oms.messaging.publisher;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class OrderEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(OrderEventPublisher.class);

    private final JmsTemplate jmsTemplate;
    
    @Value("${app.queue.processing}")
    private String processingQueue;

    public OrderEventPublisher(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public void publishValidationEvent(String requestId) {
        log.info("Publishing validation event for request: {}", requestId);
    }
    
    public void publishProcessingEvent(String requestId) {
        log.info("Publishing processing event for request: {}", requestId);
        jmsTemplate.convertAndSend(processingQueue, requestId);
    }
}
