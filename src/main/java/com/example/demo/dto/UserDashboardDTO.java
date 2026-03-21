package com.example.demo.dto;

import com.example.demo.entity.cartEntity.Cart;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDashboardDTO {
    private String customerName;
    private List<Cart> history;
    private Integer totalOrders;
}