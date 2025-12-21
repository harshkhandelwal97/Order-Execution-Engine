package com.hrsh.orderengine.orderexecutionengine.service;

@Service
public class OrderService {

    private final OrderRepository repo;
    private final OrderQueueService queue;
    private final DexRouterService router;
    private final ExecutionService execution;
    private final OrderWebSocketHandler ws;

    public OrderService(...) { }

    public UUID submitOrder(Order order) {
        order.setStatus(OrderStatus.PENDING);
        repo.save(order);

        queue.submit(() -> process(order.getId()));
        return order.getId();
    }

    private void process(UUID orderId) {
        Order order = repo.findById(orderId).orElseThrow();

        try {
            update(order, PENDING, "pending");

            update(order, ROUTING, "routing");
            DexQuote quote = router.bestQuote();

            order.setChosenDex(quote.dex());
            order.setExecutionPrice(quote.price());

            update(order, BUILDING, "building");
            String tx = execution.execute(quote.dex());

            update(order, SUBMITTED, "submitted");

            Thread.sleep(1000);
            order.setTxHash(tx);

            update(order, CONFIRMED, "confirmed:" + tx);

        } catch (Exception e) {
            order.setError(e.getMessage());
            update(order, FAILED, "failed:" + e.getMessage());
        }
    }

    private void update(Order order, OrderStatus status, String wsMsg) {
        order.setStatus(status);
        repo.save(order);
        ws.send(order.getId(), wsMsg);
    }
}

