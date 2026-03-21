package com.example.demo.controller;

import com.example.demo.entity.productEntity.Product;
import com.example.demo.dto.EnrichedCartResponse;
import com.example.demo.service.RetailService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/retail")
public class RetailController {

    private final RetailService retailService;

    public RetailController(RetailService retailService) {
        this.retailService = retailService;
    }

    /*
     * ENDPOINT 1: Catálogo Filtrado
     * URL: GET /api/retail/products/filter?category={cat}&minPrice={price}
     * Retorno: Flux<Product>
     * OBJETIVO: Invocar a retailService.getExpensiveProductsByCategory().
     * Nota: Capturar parámetros de consulta y pasarlos al flujo reactivo.
     */


    /*
     * ENDPOINT 2: Detalle de Producto
     * URL: GET /api/retail/products/{id}
     * Retorno: Mono<Product>
     * OBJETIVO: Invocar a retailService para obtener un producto por ID.
     * Nota: Uso de @PathVariable para identificar el recurso.
     */


    /*
     * ENDPOINT 3: Carrito Enriquecido (EL PLATO FUERTE)
     * URL: GET /api/retail/cart/{cartId}/details
     * Retorno: Mono<EnrichedCartResponse>
     * OBJETIVO: Orquestar la llamada al servicio que une Cart, User y Product.
     * Nota: Es el ejemplo perfecto de "Data Enrichment" en Retail.
     */


    /*
     * ENDPOINT 4: Dashboard de Usuario
     * URL: GET /api/retail/user/{userId}/dashboard
     * Retorno: Mono<Object> (O el DTO que definas para el Dashboard)
     * OBJETIVO: Llamar al método del Service que usa Mono.zip() para unir
     * el perfil del usuario con su historial de carritos.
     */


    /*
     * ENDPOINT 5: Categorías Únicas
     * URL: GET /api/retail/categories/sorted
     * Retorno: Flux<String>
     * OBJETIVO: Devolver el listado de categorías procesado por el Service.
     * Nota: Mostrar cómo WebFlux hace el streaming de Strings de forma nativa.
     */

}