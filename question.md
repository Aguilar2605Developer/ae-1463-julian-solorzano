# Preguntas — Arquitectura en Capas

## 1. ¿Qué es un controlador y de qué se encarga?
Es la capa de entrada de la API. Se encarga de recibir las peticiones HTTP del cliente, validar externamente los datos y delegar la ejecución a la capa de servicio.

## 2. ¿Qué responsabilidad tiene la capa de servicio?
Contiene toda la lógica de negocio de la aplicación. Se encarga de procesar datos, realizar cálculos, transformaciones (como el cálculo del IVA y slug) y coordinar el flujo entre los DTOs y el repositorio.

## 3. ¿Qué hace el repositorio y de qué se encarga?
Es la capa de acceso a datos. Se encarga exclusivamente de comunicarse con la base de datos (mediante Spring Data JPA) para realizar operaciones de persistencia como guardar o buscar registros.

## 4. ¿Qué es una entidad y a qué se mapea en la base de datos?
Es una clase de Kotlin anotada con `@Entity` que representa la estructura de los datos dentro de la aplicación. Se mapea de forma directa a una tabla física de la base de datos.

## 5. ¿Para qué sirve un DTO y por qué no devolvemos la entidad directamente?
Un DTO (Data Transfer Object) sirve para transportar únicamente los datos necesarios entre el cliente y el servidor. No devolvemos la entidad directamente para no exponer la estructura interna de la base de datos por seguridad y para evitar un acoplamiento innecesario.

## 6. ¿Cuál es la diferencia entre un Request y un Response?
El Request es el DTO que contiene los datos que el cliente envía hacia la API (sin ID ni campos calculados). El Response es el DTO que la API devuelve al cliente con los datos procesados, IDs generados y campos calculados.

## 7. ¿Por qué separamos la aplicación en capas? Menciona una ventaja.
Se separa para cumplir con el principio de separación de responsabilidades. Una ventaja clave es la mantenibilidad: permite modificar la lógica de negocio o cambiar la base de datos sin alterar ni romper las demás capas.

## 8. ¿Qué anotación se usa para marcar un controlador REST? ¿Y un servicio?
Para el controlador se utiliza la anotación `@RestController`. Para la capa de negocio o servicio se utiliza la anotación `@Service`.

## 9. ¿Qué hace @RequestBody en un endpoint?
Indica a Spring Boot que debe tomar el cuerpo de la petición HTTP (el JSON enviado por el cliente) y deserializarlo o transformarlo automáticamente en un objeto de Kotlin (en este caso, un DTO).

## 10. ¿Cuál es el flujo que sigue un request desde que llega hasta que se guarda en la base de datos?
El flujo es: Cliente (Postman) ➔ Controller ➔ Service (procesa, normaliza y mapea) ➔ Repository ➔ Base de Datos (H2).