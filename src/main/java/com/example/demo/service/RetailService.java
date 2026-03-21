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
     * RETO 1: Filtrado, Resiliencia y Mutabilidad Funcional
     * * Contexto: Si no hay productos en un rango de precio, el sistema debe ser capaz
     * de ampliar la búsqueda automáticamente.
     * * Objetivo:
     * 1. Consultar productos y filtrar por categoría/precio.
     * 2. Si no hay resultados, emitir un error para activar la lógica de reintento.
     * 3. Incrementar el precio dinámicamente usando AtomicReference (Thread-safe).
     * * Conceptos: switchIfEmpty para control de flujo y retryWhen para resiliencia.
     */


    /*
     * RETO 2: Orquestación en Paralelo y Composición (User Dashboard)
     * * Contexto: Optimizar el tiempo de respuesta uniendo datos de perfil y compras.
     * * Objetivo:
     * 1. Ejecutar en paralelo la búsqueda del Usuario y sus Carritos.
     * 2. Sincronizar ambos flujos mediante Mono.zip().
     * 3. Mapear a un DTO final que consolide la información del cliente.
     * * Conceptos: Paralelismo reactivo y manejo de Tuplas.
     */


    /*
     * RETO 3: Enriquecimiento de Datos (Orquestación Cross-Entity)
     * * Contexto: El carrito solo tiene IDs; el usuario necesita ver nombres y totales.
     * * Objetivo:
     * 1. Obtener el carrito base por su ID único.
     * 2. Por cada item, "saltar" al repositorio de productos (getProductById) para traer el detalle.
     * 3. Calcular subtotales y un gran total final de la orden.
     * * Conceptos: flatMap para encadenar flujos asíncronos y collectList para re-agrupar.
     */


    /*
     * RETO 4: Gestión de Fallas y Valores Predeterminados (Fallbacks)
     * * Contexto: Si un servicio externo falla, la experiencia del usuario no debe romperse.
     * * Objetivo:
     * 1. Intentar obtener un producto por ID.
     * 2. Si ocurre un error o el producto no existe, retornar un objeto "Placeholder" seguro.
     * * Conceptos: onErrorResume (errores) y switchIfEmpty (vacíos).
     */


    /*
     * RETO 5: Optimización y Transformación de Flujos
     * * Contexto: Preparar datos maestros para filtros en el frontend.
     * * Objetivo:
     * 1. Obtener todas las categorías.
     * 2. Limpiar duplicados, normalizar a mayúsculas y ordenar alfabéticamente.
     * * Conceptos: Operadores de filtrado (distinct) y ordenamiento (sort).
     */

}