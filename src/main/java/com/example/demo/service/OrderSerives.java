package com.example.demo.service;

import com.example.demo.dto.Orden;
import com.example.demo.repository.OrderRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderSerives {
    private final OrderRepository repository;

    public OrderSerives(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Orden> procesarOrderIterativo(List<Long> orderIds) { // l1 l2 l3 l4 l5
        List<Orden> result = new ArrayList<>();

        for (Long orderId : orderIds) {
            Orden order = repository.findById(orderId);

            if (order.getStatus().equals("COMPLETADO")) {
                result.add(order);
            }
        }

        return result;
    }

    public Flux<Orden> procesarOrderFluxMap(List<Long> orderIds) { // l1 l2 l3 l4 l5
        return Flux.fromIterable(orderIds)
                .map(orderId -> repository.findById(orderId)) // Order -> Flux<Order>
                .filter(order -> order.getStatus().equals("COMPLETADO"));
    }

    public Flux<Orden> procesarOrderFluxReactivo(List<Long> orderIds) {
        return Flux.fromIterable(orderIds)
                .concatMap(idOrdes -> repository.findByIdReactivo(idOrdes), 3) // Mono<Order> - Order = Flux<Mono<Order>> | Flux<Order>
                .filter(order -> order.getStatus().equals("COMPLETADO"));
    }



    public Flux<String> nombres() {
        return Flux.just("Juan", "Maria", "").filter(name -> !name.isEmpty())
                .map(nombre -> nombre.toUpperCase());
    }
}
