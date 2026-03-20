package com.example.demo.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Orden {
    private Long id;
    private Integer mesa;
    private String pedido;
    private String status;
}
