# Order Execution Engine – Complete Technical Documentation

## 1. Problem Statement

Build an Order Execution Engine that:
- Processes ONE order type (Market Order)
- Routes orders to the best DEX (Raydium or Meteora)
- Streams real-time execution updates via WebSocket
- Handles concurrency, retries, and failures
- Uses mock DEX execution (focus on architecture)

---

## 2. Why This Project Exists

In real trading systems:
- Thousands of orders arrive concurrently
- Prices vary across liquidity venues
- Execution must be observable in real time
- Failures must be retried safely

This project demonstrates how a **production-grade backend execution engine** is structured without relying on real blockchain execution.

---

## 3. Chosen Order Type: Market Order

### Why Market Order?
- Executes immediately
- No price-trigger logic
- Best for demonstrating:
  - routing
  - concurrency
  - retry logic
  - WebSocket updates

### How This Extends to Other Order Types
- **Limit Order** → Add a price watcher before execution
- **Sniper Order** → Add blockchain event listeners

The execution pipeline remains unchanged.

---

## 4. High-Level Architecture
Client
|
| HTTP POST
|
OrderController
|
v
OrderService
|
v
Execution Queue (ThreadPoolExecutor)
|
v
OrderProcessor
|
+--> DexRouter
| |
| +--> RaydiumQuoteService (mock)
| +--> MeteoraQuoteService (mock)
|
v
Execution Engine
|
v
WebSocket Publisher


---

## 5. Execution Flow (Step-by-Step)

### Step 1: Order Submission


POST /api/orders/execute


- Order validated
- Order saved in DB
- orderId returned immediately

### Step 2: Order Queuing
- Order placed into execution queue
- Max 10 concurrent executions

### Step 3: DEX Routing
- Fetch quotes from Raydium & Meteora
- Compare prices
- Select best venue

### Step 4: Execution
- Build transaction (mock)
- Submit execution
- Retry on failure (max 3 times)

### Step 5: WebSocket Updates
- Client receives real-time status updates

---

## 6. Order Lifecycle States



PENDING
↓
ROUTING
↓
BUILDING
↓
SUBMITTED
↓
CONFIRMED


### Failure Path


ANY STATE → FAILED


Each transition is:
- persisted
- broadcast via WebSocket

---

## 7. REST API

### Execute Order

**Endpoint**


POST /api/orders/execute


**Request**
```json
{
  "tokenIn": "SOL",
  "tokenOut": "USDC",
  "amount": 1.5,
  "slippage": 0.5
}


Response

{
  "orderId": "ORD-UUID"
}


Execution happens asynchronously

