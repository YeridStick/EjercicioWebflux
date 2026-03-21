package com.example.demo.service;

import com.example.demo.entity.productEntity.Product;
import com.example.demo.entity.cartEntity.Cart;
import com.example.demo.entity.userEntity.User;
import com.example.demo.dto.EnrichedCartResponse;
import com.example.demo.repository.WebClientRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class RetailService {

    private final WebClientRepository webClientRepository;

    public RetailService(WebClientRepository webClientRepository) {
        this.webClientRepository = webClientRepository;
    }

    /*
     * RETO 1: Filtrado, Resiliencia y Mutabilidad con AtomicReference
     * * Objetivo:
     * 1. Llamar a webClientRepository.getProducts().
     * 2. Filtrar por categoría y un precio máximo inicial.
     * 3. Si el flujo queda vacío (switchIfEmpty), lanzar un error para activar el reintento.
     * 4. Usar retryWhen para reintentar la búsqueda incrementando el precio dinámicamente.
     * * Conceptos Clave:
     * - AtomicReference: Para manejar el precio de forma segura entre hilos (Thread-safe).
     * - switchIfEmpty: Para detectar cuándo el filtro no dejó resultados.
     * - retryWhen: Para aplicar una estrategia de reintento funcional y elegante.
     * * Retorno: Flux<Product>
     */


    /*
     * RETO 2: Orquestación en Paralelo (ZIP)
     * Objetivo: Combinar el Mono<User> con el Flux<Cart> de un usuario.
     * Retorno: Un objeto que contenga el User y su List<Cart>.
     * Operadores: Mono.zip(), .collectList()
     */


    /*
     * RETO 3: Enriquecimiento de Datos (MODELO RETAIL)
     * Objetivo: Obtener un Cart por ID. Por cada CartItem, buscar su Product
     * en el repositorio para obtener el nombre y precio.
     * Retorno: Mono<EnrichedCartResponse> (usando ProductSummary para los ítems).
     * Operadores: .flatMap(), .map(), .collectList()
     */


    /*
     * RETO 4: Resiliencia y Fallbacks
     * Objetivo: Intentar obtener un Product por ID. Si falla o viene vacío,
     * retornar una instancia de Product con valores por defecto (usando @Builder o constructor).
     * Retorno: Mono<Product>
     * Operadores: .onErrorResume(), .switchIfEmpty()
     */


    /*
     * RETO 5: Optimización de Streams
     * Objetivo: Obtener el Flux<String> de categorías, asegurar que no haya repetidos
     * y devolverlas ordenadas alfabéticamente en Mayúsculas.
     * Retorno: Flux<String>
     * Operadores: .distinct(), .sort(), .map()
     */

}