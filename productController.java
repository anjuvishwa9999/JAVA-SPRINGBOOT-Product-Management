package com.example.productmanagement.controller;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.productmanagement.dto.productsDto;

import com.example.productmanagement.service.productServices;

@RestController
@RequestMapping("/api")
public class productController {

    private productServices productServices;
    public productController(productServices productServices){
        this.productServices=productServices;
    }
     
    @PostMapping
    public ResponseEntity<productsDto> addProduct(@RequestBody productsDto productsDto){
       productsDto addedProduct= productServices.addProduct(productsDto);
       return ResponseEntity.status(HttpStatus.CREATED).body(addedProduct);
    }

}
