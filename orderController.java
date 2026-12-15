package com.example.productmanagement.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productmanagement.dto.ordersDto;
import com.example.productmanagement.service.orderServices;

@RestController
@RequestMapping
public class orderController {

    private orderServices orderServices;
    public orderController(orderServices orderServices){
        this.orderServices=orderServices;
    }

    @PostMapping
    public ResponseEntity<ordersDto> addOrders(){
   ordersDto orders= orderServices.addOrder();
   return ResponseEntity.status(HttpStatus.OK).body(orders);
    }

}
