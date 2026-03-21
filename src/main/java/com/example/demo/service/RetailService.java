package com.example.demo.service;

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
     * RETO 1: Filtrado y Transformación Reactiva
     * Objetivo: Obtener todos los productos, pero solo retornar los que
     * pertenecen a una categoría específica y cuyo precio sea mayor a un valor dado.
     * Operadores sugeridos: .filter(), .map()
     */


    /*
     * RETO 2: Orquestación en Paralelo (ZIP)
     * Objetivo: Crear un "Perfil de Usuario Completo" que combine en una sola respuesta
     * los datos del Usuario y su lista de Carritos (compras realizadas).
     * Operadores sugeridos: Mono.zip(), .collectList()
     */


    /*
     * RETO 3: Enriquecimiento de Datos (EL MODELO RETAIL)
     * Objetivo: Dado un ID de carrito, el servicio debe buscar el carrito,
     * y por cada "productId" dentro de él, debe ir a buscar el detalle del producto
     * (nombre y precio) para calcular el total de la venta.
     * Operadores sugeridos: .flatMap(), .zipWith(), .reduce()
     */


    /*
     * RETO 4: Resiliencia y Fallbacks
     * Objetivo: Intentar obtener un producto. Si el producto no existe o la API falla,
     * retornar un "Producto por defecto" o una lista vacía sin romper el flujo.
     * Operadores sugeridos: .onErrorResume(), .switchIfEmpty()
     */


    /*
     * RETO 5: Optimización de Streams
     * Objetivo: Obtener los nombres de todas las categorías y devolverlas
     * en orden alfabético y en mayúsculas.
     * Operadores sugeridos: .distinct(), .sort(), .map()
     */

}