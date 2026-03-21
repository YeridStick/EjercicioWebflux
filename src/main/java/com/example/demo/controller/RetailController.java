package com.example.demo.controller;

import com.example.demo.dto.EnrichedCartResponse;
import com.example.demo.dto.UserDashboardDTO;
import com.example.demo.entity.productEntity.Product;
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
     * ENDPOINT 1: Catálogo Filtrado con Reintento
     * URL: GET /api/retail/products/filter?category=jewelery&price=50.0&retry=true
     * OBJETIVO: Demostrar el uso de @RequestParam y la lógica de reintento dinámico.
     */
    @GetMapping("/products/filter")
    public Flux<Product> filterProducts(
            @RequestParam String category,
            @RequestParam Double price,
            @RequestParam(defaultValue = "false") Boolean retry) {
        return retailService.filterListProduct(category, price, retry);
    }

    /*
     * ENDPOINT 2: Detalle de Producto con Resiliencia (Fallback)
     * URL: GET /api/retail/products/{id}
     * OBJETIVO: Mostrar cómo el controlador maneja un Mono que siempre responde,
     * ya sea con el dato real o con el objeto por defecto del Service.
     */
    @GetMapping("/products/{id}")
    public Mono<Product> getProductById(@PathVariable String id) {
        return retailService.getProductWithFallback(id);
    }

    /*
     * ENDPOINT 3: Carrito Enriquecido (Data Enrichment)
     * URL: GET /api/retail/cart/{cartId}/details
     * OBJETIVO: El "Plato Fuerte". Entrega un JSON complejo con cálculos de totales
     * y nombres de productos cruzados asíncronamente.
     */
    @GetMapping("/cart/{cartId}/details")
    public Mono<EnrichedCartResponse> getEnrichedCart(@PathVariable Integer cartId) {
        return retailService.getEnrichedCart(cartId);
    }

    /*
     * ENDPOINT 4: Dashboard de Usuario (Orquestación ZIP)
     * URL: GET /api/retail/user/{userId}/dashboard
     * OBJETIVO: Unir dos micro-consultas (User + Carts) en un solo DTO.
     */
    @GetMapping("/user/{userId}/dashboard")
    public Mono<UserDashboardDTO> getUserDashboard(@PathVariable Integer userId) {
        return retailService.getUserDashboard(userId);
    }

    /*
     * ENDPOINT 5: Categorías Únicas y Ordenadas
     * URL: GET /api/retail/categories/sorted
     * OBJETIVO: Mostrar la potencia de los operadores de transformación
     * (distinct, sort, map) sobre un flujo de Strings.
     */
    @GetMapping("/categories/sorted")
    public Flux<String> getCategories() {
        return retailService.getCleanCategories();
    }
}