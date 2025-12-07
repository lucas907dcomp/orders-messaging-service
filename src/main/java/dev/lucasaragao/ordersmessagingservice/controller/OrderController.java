package dev.lucasaragao.ordersmessagingservice.controller;

import dev.lucasaragao.ordersmessagingservice.dto.OrderCreatedEvent;
import dev.lucasaragao.ordersmessagingservice.service.OrderProducerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderProducerService orderProducerService;

    // Usamos o @Valid para garantir que o Jackson preencha o DTO e que as regras de
    // validação sejam aplicadas.
    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public String createOrder(@Valid @RequestBody OrderCreatedEvent order) {

        // Simulação para garantir que o ID não seja nulo antes de enviar.
        if (order.getOrderId() == null) {
            order.setOrderId(System.currentTimeMillis());
        }

        orderProducerService.sendOrder(order);

        return "Pedido " + order.getOrderId() + " recebido e processado assincronamente.";
    }
}