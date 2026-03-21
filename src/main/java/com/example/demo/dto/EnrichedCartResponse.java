package com.example.demo.dto;

import java.util.List;

public class EnrichedCartResponse {
    private Integer cartId;
    private String customerName;
    private List<ProductSummary> items;
    private Double totalOrder;
}
