package com.sai.creator_store.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai.creator_store.entities.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
