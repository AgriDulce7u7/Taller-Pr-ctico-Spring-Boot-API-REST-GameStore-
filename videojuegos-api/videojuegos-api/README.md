# 🎮 Videojuegos API - Spring Boot

API RESTful completa para gestión de videojuegos y sus desarrolladoras, construida con Spring Boot y arquitectura multicapa.

---

## 🏗️ Arquitectura del Proyecto

```
src/main/java/com/api/videojuegos/
├── VideojuegosApplication.java       # Clase principal
├── entity/
│   ├── Desarrolladora.java           # Entidad JPA + @OneToMany
│   ├── Videojuego.java               # Entidad JPA + @ManyToOne + @Transient + @PrePersist/@PreUpdate
│   └── Genero.java                   # Enum (ACCION, ESTRATEGIA, RPG, DEPORTES, OTROS)
├── repository/
│   ├── DesarrolladoraRepository.java # JpaRepository + derived queries
│   └── VideojuegoRepository.java     # Derived queries + JPQL + Native SQL
├── service/
│   ├── DesarrolladoraService.java    # Lógica de negocio desarrolladoras
│   └── VideojuegoService.java        # Validaciones + IVA + descuentos
├── controller/
│   ├── DesarrolladoraController.java # Endpoints /api/desarrolladoras
│   └── VideojuegoController.java     # Endpoints /api/videojuegos
├── exception/
│   ├── ResourceNotFoundException.java
│   ├── ErrorResponse.java
│   └── GlobalExceptionHandler.java   # @RestControllerAdvice
└── config/
    └── DataInitializer.java          # Datos de ejemplo al iniciar
```

---

## 🚀 Cómo Ejecutar

### Requisitos
- Java 17+
- Maven 3.8+

### Ejecutar con H2 (en memoria - por defecto)
```bash
mvn spring-boot:run
```

La aplicación arrancará en `http://localhost:8080`

### Consola H2 (Base de datos en memoria)
Accede a `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:videojuegosdb`
- **User:** `sa`
- **Password:** *(vacío)*

### Configurar MySQL (producción)
Edita `application.properties` y descomenta la sección MySQL:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/videojuegosdb
spring.datasource.username=root
spring.datasource.password=tu_password
spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
spring.jpa.hibernate.ddl-auto=update
```

---

## 📡 Endpoints de la API

### 🏢 Desarrolladoras `/api/desarrolladoras`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/desarrolladoras` | Listar todas |
| `GET` | `/api/desarrolladoras/{id}` | Obtener por ID |
| `POST` | `/api/desarrolladoras` | Crear nueva |

**Ejemplo POST:**
```json
{
  "nombre": "Nintendo",
  "sitioWeb": "https://www.nintendo.com"
}
```

---

### 🎮 Videojuegos `/api/videojuegos`

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| `GET` | `/api/videojuegos` | Listar todos |
| `GET` | `/api/videojuegos/{id}` | Obtener por ID |
| `POST` | `/api/videojuegos` | Crear nuevo |
| `PUT` | `/api/videojuegos/{id}` | Actualizar completo |
| `DELETE` | `/api/videojuegos/{id}` | Eliminar |
| `GET` | `/api/videojuegos/buscar?titulo={texto}` | Buscar por título |
| `GET` | `/api/videojuegos/genero?genero={genero}` | Filtrar por género |
| `GET` | `/api/videojuegos/rango-precio?min={min}&max={max}` | Filtrar por precio |
| `GET` | `/api/videojuegos/ultimos` | Últimos 5 registrados (SQL nativo) |
| `PATCH` | `/api/videojuegos/{id}/descuento?porcentaje={valor}` | Aplicar descuento |

**Géneros válidos:** `ACCION`, `ESTRATEGIA`, `RPG`, `DEPORTES`, `OTROS`

**Ejemplo POST videojuego:**
```json
{
  "titulo": "The Witcher 3: Wild Hunt",
  "precio": 39.99,
  "codigoRegistro": "CDP-WITCHER3",
  "genero": "RPG",
  "desarrolladora": {
    "id": 1
  }
}
```

**Respuesta con precioConIva:**
```json
{
  "id": 1,
  "titulo": "The Witcher 3: Wild Hunt",
  "precio": 39.99,
  "codigoRegistro": "CDP-WITCHER3",
  "genero": "RPG",
  "desarrolladora": { "id": 1, "nombre": "CD Projekt Red", "sitioWeb": "..." },
  "fechaCreacion": "2024-01-15T10:30:00",
  "fechaActualizacion": "2024-01-15T10:30:00",
  "precioConIva": 47.59
}
```

---

## ⚠️ Manejo de Errores

Todos los errores retornan un JSON estructurado:

```json
{
  "status": 400,
  "error": "Bad Request",
  "mensaje": "El precio no puede ser negativo. Precio recibido: -10.0",
  "timestamp": "2024-01-15T10:30:00"
}
```

| Código | Causa |
|--------|-------|
| `400` | Validación fallida (precio negativo, título vacío, género inválido, etc.) |
| `404` | Recurso no encontrado (videojuego o desarrolladora inexistente) |
| `500` | Error interno del servidor |

---

## 🧪 Colección Postman

Importa `VideojuegosAPI_Postman.json` en Postman para tener todas las peticiones listas.

**Orden recomendado de prueba:**
1. POST Crear desarrolladoras
2. POST Crear videojuegos (usando los IDs de las desarrolladoras)
3. GET listar, buscar por título, género, rango
4. PATCH aplicar descuentos
5. PUT actualizar, DELETE eliminar

---

## 🔧 Características Técnicas

- **Base de Datos:** H2 (dev) / MySQL (prod)
- **ORM:** Hibernate / JPA
- **Validaciones:** Bean Validation (`@NotBlank`, `@Size`, `@NotNull`)
- **Auditoría:** `@PrePersist` y `@PreUpdate` automáticos
- **Campo Calculado:** `@Transient precioConIva = precio * 1.19`
- **Consultas:** Derived Queries + JPQL + SQL Nativo
- **Excepciones:** `@RestControllerAdvice` centralizado
- **Datos Demo:** Cargados automáticamente al iniciar
