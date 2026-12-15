package com.example.productmanagement.mapper;

import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.entity.Orders;

public class OrderMapper {

    public static ordersDto mapToOrderDto(Orders orders){
        ordersDto ordersDto= new ordersDto();
        ordersDto.setOrderId(orders.getOrderId());
        ordersDto.setOrderName(orders.getOrderName());
        return ordersDto;
    }

    public static Orders mapTOrders(ordersDto ordersDto){
        Orders orders = new Orders();
        orders.setOrderId(ordersDto.getOrderId());
        orders.setOrderName(ordersDto.getOrderName());
        return orders;
    }

}
