package com.hrsh.orderengine.orderexecutionengine.repository;

import com.hrsh.orderengine.orderexecutionengine.domain.Order;

import java.util.UUID;

public interface OrderRepository extends JpaRepository<Order, UUID> {
}
