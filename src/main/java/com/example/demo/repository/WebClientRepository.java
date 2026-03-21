package com.example.demo.repository;

import com.example.demo.config.WebClientConfig;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* * NOTA PARA CLASE:
 * Utilizar el Bean de WebClient configurado en WebClientConfig.
 * Recordar que cada método debe ser NO BLOQUEANTE.
 */
@Repository
public class WebClientRepository {

    private final WebClientConfig webClientConfig;

    public WebClientRepository(WebClientConfig webClientConfig) {
        this.webClientConfig = webClientConfig;
    }

    /*
     * EJERCICIO 1: Listar todos los productos
     * Endpoint: GET /products
     * Retorno esperado: Flux<ProductDTO>
     * Objetivo: Mapear una lista JSON a un flujo reactivo.
     */



    /*
     * EJERCICIO 2: Obtener un producto por ID
     * Endpoint: GET /products/{id}
     * Retorno esperado: Mono<ProductDTO>
     * Objetivo: Manejo de respuestas unitarias y posible error 404.
     */


    /*
     * EJERCICIO 3: Listar categorías disponibles
     * Endpoint: GET /products/categories
     * Retorno esperado: Flux<String>
     * Objetivo: Trabajar con flujos de tipos simples (Strings).
     */


    /*
     * EJERCICIO 4: Obtener carritos de un usuario específico
     * Endpoint: GET /carts/user/{userId}
     * Retorno esperado: Flux<CartDTO>
     * Objetivo: Filtrado de datos desde el origen mediante Path Variables.
     */


    /*
     * EJERCICIO 5: Obtener datos de un usuario
     * Endpoint: GET /users/{id}
     * Retorno esperado: Mono<UserDTO>
     * Objetivo: Mapear objetos complejos con estructuras anidadas (Address, Name).
     */

}