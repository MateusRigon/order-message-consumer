package com.projeto.estudomensageria.messaging;

import com.projeto.estudomensageria.service.OrderMessageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class OrderCreatedConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderCreatedConsumer.class);

    private final OrderMessageService orderMessageService;

    public OrderCreatedConsumer(OrderMessageService orderMessageService) {
        this.orderMessageService = orderMessageService;
    }

    @RabbitListener(queues = "${app.rabbitmq.order-created-queue}")
    public void consume(OrderCreatedEvent event) {
        LOGGER.info("Order message consumed. orderId={}, clientId={}, items={}",
                event.getOrderId(),
                event.getClientId(),
                event.getItems() == null ? 0 : event.getItems().size());

        orderMessageService.handle(event);
    }
}
