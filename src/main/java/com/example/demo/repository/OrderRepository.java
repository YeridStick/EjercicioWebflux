package com.example.demo.repository;

import com.example.demo.dto.Orden;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.Random;

@Repository
public class OrderRepository {
    private  static Random rand = new Random();

    public Orden findById(Long oderId) {
        Orden order = new Orden();
        order.setId(oderId);
        order.setMesa((int) (Math.random() * 10));
        order.setStatus(rand.nextBoolean() ? "COMPLETADO" : "CANCELAD");
        order.setPedido("Orden #: " + oderId);

        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        return order;
    }

    public Mono<Orden> findByIdReactivo(Long oderId) {
        return Mono.just(Orden.builder()
                .id(oderId)
                .mesa((int) (Math.random() * 10))
                .pedido("Orden #: " + oderId)
                .status(rand.nextBoolean() ? "COMPLETADO" : "CANCELAD")
                .build())
                .delayElement(Duration.ofMillis(100));
    }
}
