package com.hrsh.orderengine.orderexecutionengine.service;

@Component
public class OrderWebSocketHandler extends TextWebSocketHandler {

    private final Map<UUID, WebSocketSession> sessions = new ConcurrentHashMap<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        UUID orderId = UUID.fromString(
                session.getUri().getPath().split("/")[3]
        );
        sessions.put(orderId, session);
    }

    public void send(UUID orderId, String message) {
        WebSocketSession session = sessions.get(orderId);
        if (session != null && session.isOpen()) {
            try {
                session.sendMessage(new TextMessage(message));
            } catch (IOException ignored) {}
        }
    }
}

