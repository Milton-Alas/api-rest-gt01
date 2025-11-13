# Explicación del Código de la API REST GT01

Este documento detalla la estructura de paquetes, clases y métodos de la aplicación, explicando su propósito y funcionalidad.

## Estructura de Paquetes

*   `com.ues.gt01.apirestgt01`
    *   `ApiRestGt01Application.java`
    *   `config`
    *   `controller`
    *   `dto`
        *   `request`
        *   `response`
    *   `model`
    *   `repository`
    *   `security`
        *   `jwt`
        *   `services`

---

## Detalle por Paquete y Clase

### Paquete: `com.ues.gt01.apirestgt01`

#### Clase: `ApiRestGt01Application.java`
*   **Descripción:** Es la clase principal que inicia la aplicación Spring Boot. Contiene el método `main` que arranca el servidor embebido y configura el contexto de Spring.
*   **Métodos:**
    *   `main(String[] args)`: Método estático principal que utiliza `SpringApplication.run()` para lanzar la aplicación.

### Paquete: `com.ues.gt01.apirestgt01.config`

#### Clase: `WebSecurityConfig.java`
*   **Descripción:** Configura la seguridad de la aplicación utilizando Spring Security. Define cómo se manejan la autenticación y la autorización, incluyendo la configuración de JWT, el cifrado de contraseñas y las reglas de acceso a los endpoints.
*   **Métodos:**
    *   `authenticationJwtTokenFilter()`: Define un bean para `AuthTokenFilter`, que se encarga de validar los JWT en cada petición.
    *   `authenticationProvider()`: Configura el proveedor de autenticación, utilizando `UserDetailsServiceImpl` para cargar los detalles del usuario y `BCryptPasswordEncoder` para verificar las contraseñas.
    *   `authenticationManager(AuthenticationConfiguration authConfig)`: Expone el `AuthenticationManager` que se utiliza para autenticar a los usuarios.
    *   `passwordEncoder()`: Define un bean para `BCryptPasswordEncoder`, utilizado para cifrar y verificar las contraseñas de los usuarios.
    *   `filterChain(HttpSecurity http)`: Configura la cadena de filtros de seguridad HTTP. Deshabilita CSRF, configura el manejo de excepciones para accesos no autorizados, establece la política de creación de sesiones como `STATELESS` (sin estado, ideal para JWT), y define las reglas de autorización para los endpoints (permitiendo acceso público a `/api/auth/**` y requiriendo autenticación para el resto).

### Paquete: `com.ues.gt01.apirestgt01.controller`

#### Clase: `AuthController.java`
*   **Descripción:** Controlador REST que maneja las operaciones relacionadas con la autenticación de usuarios, como el registro, inicio de sesión y cierre de sesión.
*   **Métodos:**
    *   `authenticateUser(@Valid @RequestBody LoginRequest loginRequest)`: Maneja las peticiones de inicio de sesión. Autentica al usuario con el `username` y `password` proporcionados, genera un JWT y lo devuelve en la respuesta.
    *   `registerUser(@Valid @RequestBody SignupRequest signUpRequest)`: Maneja las peticiones de registro de nuevos usuarios. Verifica si el `username` o `email` ya existen, cifra la contraseña y guarda el nuevo usuario en la base de datos.
    *   `logoutUser(@RequestHeader("Authorization") String token)`: Maneja las peticiones de cierre de sesión. Extrae el JWT de la cabecera de autorización y lo añade a una lista negra (`TokenBlacklistService`) para invalidarlo.

#### Clase: `ProductoController.java`
*   **Descripción:** Controlador REST que gestiona las operaciones CRUD (Crear, Leer, Actualizar, Eliminar) para la entidad `Producto`. Todos los endpoints de este controlador requieren autenticación.
*   **Métodos:**
    *   `getAllProductos()`: Devuelve una lista de todos los productos disponibles en la base de datos.
    *   `createProducto(@Valid @RequestBody Producto producto)`: Crea un nuevo producto con los datos proporcionados en el cuerpo de la petición.
    *   `getProductoById(@PathVariable Long id)`: (No implementado en el código actual, pero sería un método común para obtener un producto por su ID).
    *   `updateProducto(@PathVariable Long id, @Valid @RequestBody Producto productoDetails)`: (No implementado en el código actual, pero sería un método común para actualizar un producto existente).
    *   `deleteProducto(@PathVariable Long id)`: (No implementado en el código actual, pero sería un método común para eliminar un producto por su ID).

### Paquete: `com.ues.gt01.apirestgt01.dto`

Este paquete contiene las clases Data Transfer Object (DTO) utilizadas para la transferencia de datos entre el cliente y el servidor, especialmente para las peticiones y respuestas de autenticación.

#### Subpaquete: `request`

##### Clase: `LoginRequest.java`
*   **Descripción:** DTO utilizado para encapsular los datos de la petición de inicio de sesión (username y password).
*   **Atributos:** `username`, `password`.
*   **Métodos:** Getters y setters para los atributos.

##### Clase: `SignupRequest.java`
*   **Descripción:** DTO utilizado para encapsular los datos de la petición de registro de nuevo usuario (username, email y password).
*   **Atributos:** `username`, `email`, `password`.
*   **Métodos:** Getters y setters para los atributos.

#### Subpaquete: `response`

##### Clase: `JwtResponse.java`
*   **Descripción:** DTO utilizado para encapsular la respuesta del inicio de sesión exitoso, incluyendo el JWT y los detalles del usuario.
*   **Atributos:** `token`, `type` (Bearer), `id`, `username`, `email`.
*   **Métodos:** Constructor, getters y setters para los atributos.

##### Clase: `MessageResponse.java`
*   **Descripción:** DTO genérico utilizado para enviar mensajes de respuesta simples al cliente (ej. mensajes de éxito o error).
*   **Atributos:** `message`.
*   **Métodos:** Constructor, getter y setter para el atributo.

### Paquete: `com.ues.gt01.apirestgt01.model`

Este paquete contiene las clases de modelo que representan las entidades de la base de datos.

#### Clase: `Producto.java`
*   **Descripción:** Entidad que representa un producto en la base de datos. Mapeada a la tabla `productos`.
*   **Atributos:** `id` (clave primaria autogenerada), `nombre`, `descripcion`, `precio`.
*   **Anotaciones:** `@Entity`, `@Table`, `@Data` (Lombok), `@NoArgsConstructor` (Lombok), `@AllArgsConstructor` (Lombok), `@Builder` (Lombok).

#### Clase: `Usuario.java`
*   **Descripción:** Entidad que representa un usuario en la base de datos. Mapeada a la tabla `usuarios`.
*   **Atributos:** `id` (clave primaria autogenerada), `username` (único), `password`, `email` (único).
*   **Anotaciones:** `@Entity`, `@Table`, `@Data` (Lombok), `@NoArgsConstructor` (Lombok), `@AllArgsConstructor` (Lombok), `@Builder` (Lombok).

### Paquete: `com.ues.gt01.apirestgt01.repository`

Este paquete contiene las interfaces de repositorio que extienden `JpaRepository` para proporcionar operaciones de acceso a datos para las entidades de modelo.

#### Clase: `ProductoRepository.java`
*   **Descripción:** Interfaz de repositorio para la entidad `Producto`. Proporciona métodos CRUD básicos para `Producto` sin necesidad de implementación manual.
*   **Métodos:** Hereda todos los métodos de `JpaRepository<Producto, Long>`.

#### Clase: `UsuarioRepository.java`
*   **Descripción:** Interfaz de repositorio para la entidad `Usuario`. Además de los métodos CRUD básicos, define métodos personalizados para buscar usuarios por `username` y verificar la existencia de `username` o `email`.
*   **Métodos:**
    *   `findByUsername(String username)`: Busca un usuario por su nombre de usuario.
    *   `existsByUsername(String username)`: Verifica si un nombre de usuario ya existe.
    *   `existsByEmail(String email)`: Verifica si un correo electrónico ya existe.

### Paquete: `com.ues.gt01.apirestgt01.security`

Este paquete contiene las clases relacionadas con la configuración de seguridad y la implementación de JWT.

#### Subpaquete: `jwt`

##### Clase: `AuthEntryPointJwt.java`
*   **Descripción:** Implementación de `AuthenticationEntryPoint` que se encarga de manejar los errores de autenticación (ej. cuando un usuario no autenticado intenta acceder a un recurso protegido).
*   **Métodos:**
    *   `commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException)`: Se invoca cuando un usuario no autenticado intenta acceder a un recurso protegido. Envía una respuesta de error `401 Unauthorized`.

##### Clase: `AuthTokenFilter.java`
*   **Descripción:** Filtro de seguridad que intercepta las peticiones HTTP para validar los JWT presentes en la cabecera `Authorization`. También verifica si el token ha sido añadido a la lista negra.
*   **Métodos:**
    *   `doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)`: Método principal del filtro. Extrae el JWT, lo valida, verifica si está en la lista negra y, si es válido, establece la autenticación en el contexto de seguridad de Spring.
    *   `parseJwt(HttpServletRequest request)`: Método auxiliar para extraer el JWT de la cabecera `Authorization`.

##### Clase: `JwtUtils.java`
*   **Descripción:** Clase de utilidad para la generación, validación y extracción de información de los JWT.
*   **Métodos:**
    *   `generateJwtToken(Authentication authentication)`: Genera un JWT a partir de un objeto `Authentication`.
    *   `key()`: Método auxiliar para obtener la clave de firma del JWT.
    *   `getUserNameFromJwtToken(String token)`: Extrae el nombre de usuario del JWT.
    *   `validateJwtToken(String authToken)`: Valida la integridad y expiración de un JWT.

#### Subpaquete: `services`

##### Clase: `UserDetailsImpl.java`
*   **Descripción:** Implementación de la interfaz `UserDetails` de Spring Security. Contiene los detalles del usuario autenticado (ID, username, email, password y autoridades).
*   **Métodos:**
    *   `build(Usuario user)`: Método estático para construir una instancia de `UserDetailsImpl` a partir de un objeto `Usuario`.
    *   Getters para `id`, `email`, `password`, `username`.
    *   Implementaciones de los métodos de `UserDetails` (`getAuthorities`, `isAccountNonExpired`, etc.).

##### Clase: `UserDetailsServiceImpl.java`
*   **Descripción:** Implementación de la interfaz `UserDetailsService` de Spring Security. Se encarga de cargar los detalles del usuario a partir de su nombre de usuario durante el proceso de autenticación.
*   **Métodos:**
    *   `loadUserByUsername(String username)`: Busca un usuario por su nombre de usuario en la base de datos y devuelve un objeto `UserDetails` (en este caso, `UserDetailsImpl`).

### Paquete: `com.ues.gt01.apirestgt01.service`

Este paquete contiene servicios de negocio adicionales que no están directamente relacionados con la seguridad o los controladores.

#### Clase: `TokenBlacklistService.java`
*   **Descripción:** Servicio encargado de gestionar una lista negra de JWT. Los tokens añadidos a esta lista se consideran inválidos, incluso si no han expirado.
*   **Métodos:**
    *   `blacklistToken(String token)`: Añade un JWT a la lista negra.
    *   `isTokenBlacklisted(String token)`: Verifica si un JWT dado se encuentra en la lista negra.
