# Ampliación del sistema Lampreas Violeta

## Nuevas clases añadidas

### 1. Comercial
- **Propósito:** Representa a los comerciales que gestionan la venta de "lampreas" 😜.
- **Atributos:**
    - `id` (Integer)
    - `nombre` (String)
    - `apellido` (String)
    - `zona` (String)
- **Relaciones:**
    - 1:N con pedidos (un comercial puede gestionar varios pedidos)
- **DAO:** `ComercialDAO` implementa métodos CRUD y búsqueda por filtro.

### 2. Repartidor
- **Propósito:** Representa a los repartidores que entregan los pedidos.
- **Atributos:**
    - `id` (Integer)
    - `nombre` (String)
    - `apellido` (String)
    - `zona` (String)
- **Relaciones:**
    - 1:N con pedidos (un repartidor puede entregar varios pedidos)
- **DAO:** `RepartidorDAO` implementa métodos CRUD y búsqueda por filtro.

---

## Actualizaciones en el sistema

- Se agregaron opciones al **menú de consola** para:
    - Listar, insertar, buscar, actualizar y eliminar **comerciales** y **repartidores**.
- Se mantiene la lógica existente de clientes, productos y pedidos.

---

## Exportación a JSON

- Se añadió funcionalidad de exportación de datos completos del sistema usando **Jackson** (`ObjectMapper`).
- **Archivo generado:** `lampreasvioleta_export.json` en la carpeta `data/`.
- Se exportan las siguientes entidades:
    - Clientes
    - DetallesCliente
    - Productos
    - Pedidos
    - DetallesPedido
    - Comerciales
    - Repartidores
- Se configuró `Jackson` para soportar `LocalDate` en pedidos:
  ```java
  mapper.registerModule(new com.fasterxml.jackson.datatype.jsr310.JavaTimeModule());
- El JSON es estructurado y legible (pretty print)

---

## RESUMEN

- Se ampliaron las entidades con Comercial, Repartidor y DetalleCliente.
- Se implementaron DAOs para las nuevas clases, integrados con el sistema.
- Se añadió exportación a JSON para todo el modelo de datos.
- El sistema está listo para ejecutar operaciones CRUD y generar un backup JSON completo.