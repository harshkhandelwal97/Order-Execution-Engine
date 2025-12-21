package com.hrsh.orderengine.orderexecutionengine.controller;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService service;

    @PostMapping("/execute")
    public ResponseEntity<?> execute(@RequestBody Order order) {
        UUID id = service.submitOrder(order);
        return ResponseEntity.ok(Map.of("orderId", id));
    }
}
