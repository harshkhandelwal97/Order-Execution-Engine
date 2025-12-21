package com.hrsh.orderengine.orderexecutionengine.config;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final OrderWebSocketHandler handler;

    public WebSocketConfig(OrderWebSocketHandler handler) {
        this.handler = handler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(handler, "/ws/orders/{orderId}")
                .setAllowedOrigins("*");
    }
}

