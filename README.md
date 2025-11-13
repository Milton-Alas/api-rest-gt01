# API REST GT01

## Descripción

Este proyecto es una API REST desarrollada con Spring Boot que proporciona funcionalidades para la gestión de productos y un sistema de autenticación basado en JSON Web Tokens (JWT). Permite a los usuarios registrarse, iniciar sesión, y luego acceder a recursos protegidos para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) sobre productos.

## Funcionalidades Implementadas

La API ofrece los siguientes endpoints principales:

### Autenticación (`/api/auth`)

*   `POST /api/auth/register`: Registra un nuevo usuario en el sistema.
    *   **Request Body:** `{ "username": "...", "email": "...", "password": "..." }`
    *   **Response:** Mensaje de éxito o error.
*   `POST /api/auth/login`: Autentica a un usuario existente y devuelve un JWT.
    *   **Request Body:** `{ "username": "...", "password": "..." }`
    *   **Response:** `{ "accessToken": "...", "id": ..., "username": "...", "email": "..." }`
*   `POST /api/auth/logout`: Invalida el JWT proporcionado en la cabecera de autorización, añadiéndolo a una lista negra (blacklist) en el servidor.

### Gestión de Productos (`/api/productos`)

*   `POST /api/productos`: Crea un nuevo producto (requiere autenticación).
    *   **Request Body:** `{ "nombre": "...", "descripcion": "...", "precio": ... }`
    *   **Response:** El producto creado.
*   `GET /api/productos`: Obtiene todos los productos (requiere autenticación).
    *   **Response:** Lista de productos.


## Tecnologías Utilizadas

*   **Spring Boot:** Framework principal para el desarrollo de la API REST.
*   **Spring Security:** Para la autenticación y autorización.
*   **JSON Web Tokens (JWT):** Para la autenticación sin estado.
*   **Maven:** Herramienta de gestión de proyectos y dependencias.
*   **Database:** Postgres.
*   **Lombok:** Para reducir el código boilerplate.

## Cómo Probar la API

Sigue estos pasos para levantar y probar la API:

### 1. Clonar el Repositorio (si aplica)

Si este proyecto está en un repositorio Git, clónalo:
```bash
git clone <URL_DEL_REPOSITORIO>
cd api-rest-gt01
```

### 2. Compilar y Ejecutar la Aplicación

Asegúrate de tener Java 17 (o la versión configurada en `pom.xml`) y Maven instalados.

```bash
./mvnw spring-boot:run
```
La aplicación se iniciará en `http://localhost:8080`.

### 3. Probar los Endpoints (usando Postman, Insomnia o cURL)

#### A. Registro de Usuario

*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/auth/register`
*   **Headers:** `Content-Type: application/json`
*   **Body (JSON):**
    ```json
    {
      "username": "testuser",
      "email": "test@example.com",
      "password": "password123"
    }
    ```

#### B. Inicio de Sesión (Login)

*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/auth/login`
*   **Headers:** `Content-Type: application/json`
*   **Body (JSON):**
    ```json
    {
      "username": "testuser",
      "password": "password123"
    }
    ```
    **Resultado:** Recibirás un JSON con el `accessToken` (tu JWT). **Copia este token**, lo necesitarás para las siguientes peticiones.

#### C. Crear un Producto (Requiere Autenticación)

*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/productos`
*   **Headers:**
    *   `Content-Type: application/json`
    *   `Authorization: Bearer <TU_JWT_AQUÍ>` (Reemplaza `<TU_JWT_AQUÍ>` con el token obtenido en el paso B)
*   **Body (JSON):**
    ```json
    {
      "nombre": "Laptop Gaming",
      "descripcion": "Potente laptop para juegos",
      "precio": 1200.50
    }
    ```

#### D. Obtener Todos los Productos (Requiere Autenticación)

*   **Método:** `GET`
*   **URL:** `http://localhost:8080/api/productos`
*   **Headers:** `Authorization: Bearer <TU_JWT_AQUÍ>`

#### E. Cerrar Sesión (Logout)

*   **Método:** `POST`
*   **URL:** `http://localhost:8080/api/auth/logout`
*   **Headers:** `Authorization: Bearer <TU_JWT_AQUÍ>`
    **Resultado:** Después de esta petición, el JWT que usaste será invalidado. Si intentas usarlo nuevamente para acceder a recursos protegidos, recibirás un error de "Unauthorized".

---
**Nota:** La implementación de `logout` utiliza un `TokenBlacklistService` en memoria. Esto significa que los tokens invalidados se almacenan en una lista negra que se reinicia cada vez que la aplicación se detiene y se vuelve a iniciar. Para un entorno de producción, esta lista negra debería ser persistente (ej. en una base de datos o caché distribuida como Redis).
