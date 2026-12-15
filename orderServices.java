package com.example.productmanagement.service;

import org.springframework.stereotype.Service;

import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.entity.Orders;
import com.example.productmanagement.mapper.OrderMapper;
import com.example.productmanagement.repository.ordersRepo;

@Service
public class orderServices {

    private ordersRepo ordersRepo;
    public orderServices(ordersRepo ordersRepo){
        this.ordersRepo=ordersRepo;
    }

    public ordersDto addOrder(){
        Orders addOrders = OrderMapper.mapTOrders(null);
        Orders saveOrders = ordersRepo.save(addOrders);
        return OrderMapper.mapToOrderDto(saveOrders);
    }

}
