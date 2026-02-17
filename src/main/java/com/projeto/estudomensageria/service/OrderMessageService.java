package com.projeto.estudomensageria.service;

import com.projeto.estudomensageria.messaging.OrderCreatedConsumer;
import com.projeto.estudomensageria.messaging.OrderCreatedEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Service
public class OrderMessageService {

    public static final String E_001 = "E001";
    public static final String E_100 = "E100";
    public static final String V_008 = "V008";

    private static final Logger LOGGER = LoggerFactory.getLogger(OrderMessageService.class);

    @Autowired
    private LogClientService logClientService;

    private final List<OrderCreatedEvent> consumedMessages = new CopyOnWriteArrayList<>();

    public void handle(OrderCreatedEvent event) {
        consumedMessages.add(event);

        logClientService.sendLog(E_001, " - mensagem recebida", event.getOrderId());
        LOGGER.info(E_001+" - mensagem recebida");

        //enviar para outra fila
        logClientService.sendLog(V_008, "- envio para fila", event.getOrderId());

        logClientService.sendLog(V_008, "- enviado para fila com sucesso", event.getOrderId());


        logClientService.sendLog(E_100, "- mensagem consumida", event.getOrderId());

        LOGGER.info(E_100+" - mensagem consumida");
    }

    public List<OrderCreatedEvent> getConsumedMessages() {
        return new ArrayList<>(consumedMessages);
    }
}
