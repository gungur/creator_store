package com.sai.creator_store.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai.creator_store.entities.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
