package com.example.demo.controller;

import com.example.demo.dto.Orden;
import com.example.demo.service.OrderSerives;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class OrderController {
    private final OrderSerives serives;

    public OrderController(OrderSerives serives) {
        this.serives = serives;
    }

    @GetMapping("/iterativo")
    public List<Orden> getOrders(@RequestParam List<Long> ids) {
        return serives.procesarOrderIterativo(ids);
    }


    @GetMapping("/reactivo-map")
    public Flux<Orden> getOrdersFlux(@RequestParam List<Long> ids) {
        return serives.procesarOrderFluxMap(ids);
    }

    @GetMapping("/reactivo-flatmap")
    public Flux<Orden> getOrdersFluxFlatmap(@RequestParam List<Long> ids) {
        return serives.procesarOrderFluxReactivo(ids);
    }
}
