package com.projeto.estudomensageria.service;

import com.projeto.estudomensageria.messaging.OrderCreatedEvent;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class OrderMessageService {

    private final List<OrderCreatedEvent> consumedMessages = new CopyOnWriteArrayList<>();

    public void handle(OrderCreatedEvent event) {
        consumedMessages.add(event);

        // TODO: put your business logic here (persist, call another API, etc.)
    }

    public List<OrderCreatedEvent> getConsumedMessages() {
        return new ArrayList<>(consumedMessages);
    }
}
