package dev.lucasaragao.ordersmessagingservice.service;

import dev.lucasaragao.ordersmessagingservice.config.RabbitMQConfig;
import dev.lucasaragao.ordersmessagingservice.dto.OrderCreatedEvent;
import dev.lucasaragao.ordersmessagingservice.dto.OrderItemEvent;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import java.math.BigDecimal;
import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class) // Habilita o Mockito
class OrderProducerServiceTest {

    @Mock
    private RabbitTemplate rabbitTemplate; // Cria um RabbitTemplate "falso"

    @InjectMocks
    private OrderProducerService orderProducerService; // Injeta o falso no Service real

    @Test
    @DisplayName("Deve enviar mensagem para o RabbitMQ com sucesso")
    void shouldSendOrderToRabbitMQ() {
        // 1. Arrange (Prepara o cenário)
        OrderCreatedEvent event = new OrderCreatedEvent(
                1L,
                100L,
                List.of(new OrderItemEvent("Mouse", 1, BigDecimal.TEN)),
                BigDecimal.TEN
        );

        // 2. Act (Executa a ação)
        orderProducerService.sendOrder(event);

        // 3. Assert (Verifica o resultado)
        // Verificamos se o método 'convertAndSend' do rabbitTemplate foi chamado
        // EXATAMENTE com a exchange certa, a routing key certa e o evento certo.
        verify(rabbitTemplate).convertAndSend(
                eq(RabbitMQConfig.ORDER_EXCHANGE),
                eq(RabbitMQConfig.ORDER_ROUTING_KEY),
                eq(event)
        );
    }
}