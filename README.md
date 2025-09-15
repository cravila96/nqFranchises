# API de Gestión de Franquicias

Este proyecto es una API RESTful construida con Spring WebFlux para gestionar una red de franquicias, sus sucursales y el inventario de productos. La arquitectura sigue los principios de **Clean Architecture**, separando el dominio del negocio de los detalles de infraestructura.

## Cómo Empezar

Sigue estos pasos para configurar y ejecutar el proyecto en tu entorno local.

### Prerrequisitos

*   Java 17 o superior.
*   Gradle 8.0 o superior.
*   Podman (o Docker) para ejecutar la base de datos.

### 1. Levantar la Base de Datos

La aplicación utiliza una base de datos PostgreSQL. Ejecuta el siguiente comando para iniciar un contenedor con la configuración necesaria:

```bash
podman run --rm -d -p 5432:5432 -e POSTGRES_USER=user -e POSTGRES_PASSWORD=pass -e POSTGRES_DB=franchisesdb --name franchises-postgres postgres:15-alpine
```

### 2. Crear las Tablas

Conéctate a la base de datos que acabas de crear (usando tu cliente de base de datos preferido) y ejecuta el siguiente script DDL para crear la estructura de tablas:

<details>
  <summary>Ver Script SQL DDL</summary>
  
  ```sql
  -- Tabla para las franquicias 
  CREATE TABLE IF NOT EXISTS franchises (
      id SERIAL PRIMARY KEY,
      name VARCHAR(255) NOT NULL
  );
  
  -- Tabla para las sucursales con relacion con las franquicias
  CREATE TABLE IF NOT EXISTS branches (
      id SERIAL PRIMARY KEY,
      name VARCHAR(255) NOT NULL,
      franchise_id INTEGER NOT NULL,
      CONSTRAINT fk_franchise
          FOREIGN KEY (franchise_id)
          REFERENCES franchises (id)
  );
  
  -- Tabla para los productos con relacion a las sucursales
  CREATE TABLE IF NOT EXISTS products (
      id SERIAL PRIMARY KEY,
      name VARCHAR(255) NOT NULL,
      stock INTEGER NOT NULL,
      branch_id INTEGER NOT NULL,
      CONSTRAINT fk_branch
          FOREIGN KEY (branch_id)
          REFERENCES branches (id)
  );
  ```
</details>

### 3. Configurar Variables de Entorno

La aplicación se conecta a la base de datos usando las credenciales proporcionadas como variables de entorno. Asegúrate de exportarlas en tu terminal o configurarlas en tu IDE:

```bash
export SPRING_R2DBC_URL=r2dbc:postgresql://localhost:5432/franchisesdb
export SPRING_R2DBC_USERNAME=user
export SPRING_R2DBC_PASSWORD=pass
```

### 4. Ejecutar la Aplicación

Finalmente, inicia la aplicación con el siguiente comando de Gradle:

```bash
./gradlew bootRun
```

La API estará disponible en `http://localhost:8080`.

## Colección de Postman

Para facilitar las pruebas de la API, se incluye una colección de Postman en el proyecto. Puedes importarla siguiendo estos pasos:

1.  En Postman, ve a `File > Import...`.
2.  Selecciona el archivo ubicado en la raíz del proyecto: `postman/Franchises.postman_collection.json`.
3.  ¡Listo! Ahora tendrás todos los endpoints listos para usar.

## Endpoints de la API

A continuación se describen los endpoints implementados.

### Crear una Franquicia
*   **Endpoint:** `POST /api/franchises`
*   **Descripción:** Registra una nueva franquicia en el sistema.
*   **Ejemplo:**
    ```bash
    curl -X POST http://localhost:8080/api/franchises -H "Content-Type: application/json" -d '{"name": "Mi Franquicia Estrella"}'
    ```

### Agregar una Sucursal
*   **Endpoint:** `POST /api/branches`
*   **Descripción:** Agrega una nueva sucursal a una franquicia existente.
*   **Ejemplo:**
    ```bash
    curl -X POST http://localhost:8080/api/branches -H "Content-Type: application/json" -d '{"name": "Sucursal Centro", "franchiseId": 1}'
    ```

### Agregar un Producto
*   **Endpoint:** `POST /api/products`
*   **Descripción:** Agrega un nuevo producto con su stock a una sucursal específica.
*   **Ejemplo:**
    ```bash
    curl -X POST http://localhost:8080/api/products -H "Content-Type: application/json" -d '{"name": "Café Americano", "stock": 150, "branchId": 1}'
    ```

### Eliminar un Producto
*   **Endpoint:** `DELETE /api/products/{productId}`
*   **Descripción:** Elimina un producto de una sucursal.
*   **Ejemplo:**
    ```bash
    curl -X DELETE http://localhost:8080/api/products/a1b2c3d4-e5f6-g7h8-i9j0-k1l2m3n4o5p6
    ```

### Actualizar una Franquicia
*   **Endpoint:** `PATCH /api/franchises/{franchiseId}`
*   **Descripción:** Permite modificar el nombre de una franquicia existente.
*   **Ejemplo:**
    ```bash
    curl -X PATCH http://localhost:8080/api/franchises/a1b2c3d4-e5f6-g7h8-i9j0-k1l2m3n4o5p6 -H "Content-Type: application/json" -d '{"name": "Mi Franquicia Renovada"}'
    ```

### Actualizar una Sucursal
*   **Endpoint:** `PATCH /api/branches/{branchId}`
*   **Descripción:** Permite modificar el nombre de una sucursal existente.
*   **Ejemplo:**
    ```bash
    curl -X PATCH http://localhost:8080/api/branches/b1c2d3e4-f5g6-h7i8-j9k0-l1m2n3o4p5q6 -H "Content-Type: application/json" -d '{"name": "Sucursal Norte Renovada"}'
    ```

### Actualizar un Producto
*   **Endpoint:** `PATCH /api/products/{productId}`
*   **Descripción:** Permite modificar el nombre y/o el stock de un producto existente.
*   **Ejemplo:**
    ```bash
    curl -X PATCH http://localhost:8080/api/products/a1b2c3d4-e5f6-g7h8-i9j0-k1l2m3n4o5p6 -H "Content-Type: application/json" -d '{"name": "Café Americano Premium", "stock": 200}'
    ```

### Reporte de Mayor Stock por Sucursal
*   **Endpoint:** `GET /api/franchises/{franchiseId}/most-stocked-products`
*   **Descripción:** Devuelve una lista con el producto de mayor stock para cada sucursal de una franquicia específica.
*   **Ejemplo:**
    ```bash
    curl http://localhost:8080/api/franchises/a1b2c3d4-e5f6-g7h8-i9j0-k1l2m3n4o5p6/most-stocked-products
    ```

## Tecnologías y Arquitectura

*   **Framework:** Spring Boot 3 con Spring WebFlux (Programación Reactiva).
*   **Lenguaje:** Java 17.
*   **Base de Datos:** PostgreSQL con R2DBC (Reactive Relational Database Connectivity).
*   **Arquitectura:** Clean Architecture, separando las responsabilidades en módulos de `domain`, `usecases`, `infrastructure` y `application`.
*   **API:** Endpoints funcionales con `RouterFunctions` y `Handlers`.
