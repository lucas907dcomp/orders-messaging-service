package dev.lucasaragao.ordersmessagingservice.listener;

import dev.lucasaragao.ordersmessagingservice.config.RabbitMQConfig;
import dev.lucasaragao.ordersmessagingservice.dto.OrderCreatedEvent;
import dev.lucasaragao.ordersmessagingservice.entity.OrderEntity;
import dev.lucasaragao.ordersmessagingservice.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderListener {

    private final OrderRepository orderRepository;

    // @RabbitListener fica "ouvindo" a fila.
    // Assim que cair uma mensagem, esse método dispara.
    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_QUEUE)
    public void listen(OrderCreatedEvent event) {
        log.info("Mensagem recebida da fila: {}", event);

        // 1. Mapear DTO para Entidade
        OrderEntity entity = new OrderEntity();
        entity.setExternalOrderId(event.getOrderId());
        entity.setCustomerId(event.getCustomerId());
        entity.setTotalAmount(event.getTotalAmount());
        entity.setStatus("PROCESSED");

        // 2. Salvar no Banco
        try {
            orderRepository.save(entity);
            log.info("Pedido salvo no banco com sucesso! ID: {}", entity.getId());
        } catch (Exception e) {
            log.error("Erro ao salvar pedido no banco", e);

        }
    }
}