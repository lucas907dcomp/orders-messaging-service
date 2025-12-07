package dev.lucasaragao.ordersmessagingservice.service;

import dev.lucasaragao.ordersmessagingservice.config.RabbitMQConfig;
import dev.lucasaragao.ordersmessagingservice.dto.OrderCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderProducerService {

    // O RabbitTemplate é injetado, pronto para enviar JSON graças ao nosso Config.
    private final RabbitTemplate rabbitTemplate;

    public void sendOrder(OrderCreatedEvent event) {
        // Log estruturado: Crucial para o Actuator/Observabilidade
        log.info("Recebendo novo pedido e enviando para a fila. Order ID: {}", event.getOrderId());

        // 1. Simulação da Lógica de Negócio (ex: verificar estoque, calcular frete)

        // 2. Envio para o RabbitMQ
        // Enviamos para a EXCHANGE, que usa a ROUTING_KEY para achar a Fila.
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.ORDER_EXCHANGE,
                RabbitMQConfig.ORDER_ROUTING_KEY,
                event
        );

        log.info("Pedido {} enviado com sucesso para o RabbitMQ.", event.getOrderId());
    }
}