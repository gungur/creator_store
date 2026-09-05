package com.sai.creator_store.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sai.creator_store.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
