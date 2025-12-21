package com.hrsh.orderengine.orderexecutionengine.domain;


@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue
    private UUID id;

    private String tokenIn;
    private String tokenOut;
    private double amount;

    private String chosenDex;
    private double executionPrice;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String txHash;
    private String error;

    private Instant createdAt = Instant.now();

}
