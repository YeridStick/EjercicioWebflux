package com.example.demo.service;

import com.example.demo.entity.productEntity.Product;
import com.example.demo.entity.cartEntity.Cart;
import com.example.demo.entity.userEntity.User;
import com.example.demo.dto.EnrichedCartResponse;
import com.example.demo.dto.ProductSummary;
import com.example.demo.dto.UserDashboardDTO;
import com.example.demo.repository.WebClientRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.util.retry.Retry;

import java.util.concurrent.atomic.AtomicReference;

@Service
public class RetailService {

    private final WebClientRepository webClientRepository;

    public RetailService(WebClientRepository webClientRepository) {
        this.webClientRepository = webClientRepository;
    }

    /*
     * RETO 1: Filtrado, Resiliencia y Mutabilidad Funcional
     * * Contexto: Si no hay productos en un rango de precio, el sistema debe ser capaz
     * de ampliar la búsqueda automáticamente.
     * * Objetivo:
     * 1. Consultar productos y filtrar por categoría/precio.
     * 2. Si no hay resultados, emitir un error para activar la lógica de reintento.
     * 3. Incrementar el precio dinámicamente usando AtomicReference (Thread-safe).
     * * Conceptos: switchIfEmpty para control de flujo y retryWhen para resiliencia.
     */
    public Flux<Product> filterListProduct(String category, Double price, Boolean reintentar) {
        AtomicReference<Double> currentPrice = new AtomicReference<>(price);

        return webClientRepository.getProducts()
                .filter(p -> p.getCategory().equals(category) && p.getPrice() <= currentPrice.get())
                .switchIfEmpty(Mono.error(new RuntimeException("Sin resultados")))
                .retryWhen(Retry.max(3)
                        .filter(throwable -> reintentar)
                        .doBeforeRetry(retrySignal -> {
                            currentPrice.updateAndGet(v -> v + 50.0);
                            System.out.println("Reintentando con: " + currentPrice.get());
                        })
                )
                .onErrorResume(e -> Flux.empty());
    }

    /*
     * RETO 2: Orquestación en Paralelo y Composición (User Dashboard)
     * * Contexto: Optimizar el tiempo de respuesta uniendo datos de perfil y compras.
     * * Objetivo:
     * 1. Ejecutar en paralelo la búsqueda del Usuario y sus Carritos.
     * 2. Sincronizar ambos flujos mediante Mono.zip().
     * 3. Mapear a un DTO final que consolide la información del cliente.
     * * Conceptos: Paralelismo reactivo y manejo de Tuplas.
     */
    public Mono<UserDashboardDTO> getUserDashboard(Integer userId) {
        return Mono.zip(
                webClientRepository.getUserById(userId),
                webClientRepository.getCartsByUserId(userId).collectList()
        ).map(tuple -> UserDashboardDTO.builder()
                .customerName(tuple.getT1().getUsername() + " " + tuple.getT1().getEmail())
                .history(tuple.getT2())
                .totalOrders(tuple.getT2().size())
                .build());
    }

    /*
     * RETO 3: Enriquecimiento de Datos (Orquestación Cross-Entity)
     * * Contexto: El carrito solo tiene IDs; el usuario necesita ver nombres y totales.
     * * Objetivo:
     * 1. Obtener el carrito base por su ID único.
     * 2. Por cada item, "saltar" al repositorio de productos (getProductById) para traer el detalle.
     * 3. Calcular subtotales y un gran total final de la orden.
     * * Conceptos: flatMap para encadenar flujos asíncronos y collectList para re-agrupar.
     */
    public Mono<EnrichedCartResponse> getEnrichedCart(Integer cartId) {
        return webClientRepository.getCartById(cartId)
                .flatMap(cart -> Flux.fromIterable(cart.getProducts())
                        .flatMap(item -> webClientRepository.getProductById(item.getProductId().toString())
                                .map(product -> {
                                    ProductSummary s = new ProductSummary();
                                    s.setProductName(product.getTitle());
                                    s.setUnitPrice(product.getPrice());
                                    s.setQuantity(item.getQuantity());
                                    s.setSubtotal(product.getPrice() * item.getQuantity());
                                    return s;
                                }))
                        .collectList()
                        .map(summaries -> {
                            EnrichedCartResponse res = new EnrichedCartResponse();
                            res.setCartId(cart.getId());
                            res.setItems(summaries);
                            res.setTotalOrder(summaries.stream().mapToDouble(ProductSummary::getSubtotal).sum());
                            return res;
                        }));
    }

    /*
     * RETO 4: Gestión de Fallas y Valores Predeterminados (Fallbacks)
     * * Contexto: Si un servicio externo falla, la experiencia del usuario no debe romperse.
     * * Objetivo:
     * 1. Intentar obtener un producto por ID.
     * 2. Si ocurre un error o el producto no existe, retornar un objeto "Placeholder" seguro.
     * * Conceptos: onErrorResume (errores) y switchIfEmpty (vacíos).
     */
    public Mono<Product> getProductWithFallback(String id) {
        Product defaultProduct = new Product();
        defaultProduct.setTitle("Producto no disponible");

        return webClientRepository.getProductById(id)
                .onErrorResume(e -> Mono.just(defaultProduct))
                .switchIfEmpty(Mono.just(defaultProduct));
    }

    /*
     * RETO 5: Optimización y Transformación de Flujos
     * * Contexto: Preparar datos maestros para filtros en el frontend.
     * * Objetivo:
     * 1. Obtener todas las categorías.
     * 2. Limpiar duplicados, normalizar a mayúsculas y ordenar alfabéticamente.
     * * Conceptos: Operadores de filtrado (distinct) y ordenamiento (sort).
     */
    public Flux<String> getCleanCategories() {
        return webClientRepository.listCategories()
                .distinct()
                .map(String::toUpperCase)
                .sort();
    }
}