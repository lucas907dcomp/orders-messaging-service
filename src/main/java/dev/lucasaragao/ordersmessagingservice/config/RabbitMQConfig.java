package dev.lucasaragao.ordersmessagingservice.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String ORDER_CREATED_QUEUE = "orders.v1.order-created";
    public static final String ORDER_EXCHANGE = "orders.v1.exchange";
    public static final String ORDER_ROUTING_KEY = "orders.v1.order-created.routing-key";

    // 1. Cria a Fila (Queue)
    @Bean
    public Queue orderQueue() {
        return new Queue(ORDER_CREATED_QUEUE, true);
    }

    // 2. Cria a Exchange (O 'Distribuidor' de mensagens)
    @Bean
    public DirectExchange orderExchange() {
        return new DirectExchange(ORDER_EXCHANGE);
    }

    // 3. Liga a Fila na Exchange (Binding)
    // Isso garante que mensagens com a ROUTING_KEY correta sejam entregues à fila.
    @Bean
    public Binding binding(Queue queue, DirectExchange exchange) {
        return BindingBuilder.bind(queue).to(exchange).with(ORDER_ROUTING_KEY);
    }

    // 4. Configura o Conversor para JSON
    @Bean
    public Jackson2JsonMessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    // 5. Configura o Template com o conversor JSON
    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter());
        return template;
    }
}