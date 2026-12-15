package com.example.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Cart;

@Component
public interface cartRepo extends JpaRepository<Cart,Long> {

}
