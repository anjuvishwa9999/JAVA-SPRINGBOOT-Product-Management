package com.example.productmanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import com.example.productmanagement.entity.Orders;

@Component
public interface ordersRepo extends JpaRepository<Orders,Long>{

}
