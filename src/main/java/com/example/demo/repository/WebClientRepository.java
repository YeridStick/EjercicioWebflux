package com.example.demo.repository;

import com.example.demo.config.WebClientConfig;
import com.example.demo.entity.cartEntity.CartItem;
import com.example.demo.entity.productEntity.Product;
import com.example.demo.entity.cartEntity.Cart;
import com.example.demo.entity.userEntity.User;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Repository;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/* * NOTA PARA CLASE:
 * Utilizar el Bean de WebClient configurado en WebClientConfig.
 * Recordar que cada método debe ser NO BLOQUEANTE.
 */
@Repository
public class WebClientRepository {

    private final WebClient jsonPlaceholderClient;

    public WebClientRepository(WebClient jsonPlaceholderClient) {
        this.jsonPlaceholderClient = jsonPlaceholderClient;
    }


    /*
     * EJERCICIO 1: Listar todos los productos
     * Endpoint: GET /products
     * Retorno esperado: Flux<Product>
     * Objetivo: Mapear una lista JSON a un flujo reactivo usando la entidad Product.
     */
    public Flux<Product> getProducts() {
        return this.jsonPlaceholderClient.get()
                .uri("/products") // Se concatena a https://fakestoreapi.com
                .retrieve()
                .onStatus(HttpStatusCode::isError, response ->
                        Mono.error(new RuntimeException("Error al conectar con la API de productos"))
                )
                .bodyToFlux(Product.class);
    }


    /*
     * EJERCICIO 2: Obtener un producto por ID
     * Endpoint: GET /products/{id}
     * Retorno esperado: Mono<Product>
     * Objetivo: Manejo de respuestas unitarias. Si no existe, manejar el error 404.
     */
    public Mono<Product> getProductById(String id) {
        return this.jsonPlaceholderClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .bodyToMono(Product.class)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found")))
                .doOnSuccess(product -> System.out.println("Producto cargado: " + product.getTitle()));
    }


    /*
     * EJERCICIO 3: Listar categorías disponibles
     * Endpoint: GET /products/categories
     * Retorno esperado: Flux<String>
     * Objetivo: Trabajar con flujos de tipos simples (Strings) directamente desde la API.
     */
    public Flux<String> listCategories() {
        return this.jsonPlaceholderClient.get()
                .uri("/products/categories")
                .retrieve()
                .bodyToFlux(String.class);
    }


    /*
     * EJERCICIO 4: Obtener carritos de un usuario específico
     * Endpoint: GET /carts/user/{userId}
     * Retorno esperado: Flux<Cart>
     * Objetivo: Filtrado de datos usando la entidad Cart y su lista de CartItem.
     */
    public Flux<Cart> getCartsByUserId(Integer userId) {
        return this.jsonPlaceholderClient.get()
                .uri("/carts/user/{userId}", userId)
                .retrieve()
                .bodyToFlux(Cart.class);
    }


    /*
     * EJERCICIO 5: Obtener datos de un usuario
     * Endpoint: GET /users/{id}
     * Retorno esperado: Mono<User>
     * Objetivo: Mapear la entidad User que incluye la clase anidada Address.
     */
    public Mono<User> getUserById(Integer id) {
        return this.jsonPlaceholderClient.get()
                .uri("/users/{id}", id)
                .retrieve()
                .bodyToMono(User.class);
    }

    /*
     * EJERCICIO EXTRA: Obtener un carrito por su ID único
     * Endpoint: GET /carts/{id}
     * Retorno esperado: Mono<Cart>
     * Objetivo: Obtener la estructura del carrito para luego enriquecerla.
     */
    public Mono<Cart> getCartById(Integer id) {
        return this.jsonPlaceholderClient.get()
                .uri("/carts/{id}", id)
                .retrieve()
                .bodyToMono(Cart.class);
    }

    /*
     * EJERCICIO EXTRA: Obtener un carrito por su ID único
     * Endpoint: GET /carts/{id}
     * Retorno esperado: Mono<Cart>
     * Objetivo: Obtener la estructura del carrito para luego enriquecerla.
     */
}