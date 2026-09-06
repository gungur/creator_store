package com.sai.creator_store.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sai.creator_store.dto.OrderRequest;
import com.sai.creator_store.entities.Order;
import com.sai.creator_store.services.OrderService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

	private final OrderService orderService;

	@PostMapping
	public Order createOrder(@Valid @RequestBody OrderRequest orderRequest) {
		return orderService.createOrder(orderRequest);
	}

}
