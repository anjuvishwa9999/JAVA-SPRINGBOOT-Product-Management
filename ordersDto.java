package com.example.productmanagement.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ordersDto {
    private Long orderId;
    private String orderName;

}
