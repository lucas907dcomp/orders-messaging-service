package dev.lucasaragao.ordersmessagingservice.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "tb_orders") // Nome da tabela no Postgres
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // O ID que veio no pedido externo (caso queira manter o original)
    private Long externalOrderId;

    private Long customerId;

    private BigDecimal totalAmount;

    // Status do processamento (ex: PROCESSED)
    private String status;
}