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
     * OBJETIVO: Invocar al servicio para obtener productos filtrados.
     * Nota: Mostrar cómo recibir RequestParams de forma reactiva.
     */


    /*
     * ENDPOINT 2: Detalle de Producto
     * URL: GET /api/retail/products/{id}
     * Retorno: Mono<Product>
     * OBJETIVO: Buscar un producto específico por su ID.
     */


    /*
     * ENDPOINT 3: Carrito Enriquecido (EL PLATO FUERTE)
     * URL: GET /api/retail/cart/{cartId}/details
     * Retorno: Mono<EnrichedCartResponse>
     * OBJETIVO: Este endpoint debe llamar a la lógica más compleja del Service,
     * donde se cruzan datos de Carrito, Usuario y Productos.
     */


    /*
     * ENDPOINT 4: Dashboard de Usuario
     * URL: GET /api/retail/user/{userId}/dashboard
     * Retorno: Mono<UserDashboardDTO>
     * OBJETIVO: Demostrar cómo se entrega una respuesta compuesta (ZIP)
     * que une perfil y lista de compras.
     */


    /*
     * ENDPOINT 5: Categorías Únicas
     * URL: GET /api/retail/categories/sorted
     * Retorno: Flux<String>
     * OBJETIVO: Devolver las categorías procesadas (Mayúsculas y Ordenadas).
     */

}