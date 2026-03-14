# 🛒 Microservicio de Productos - E-Commerce
**Arquitectura de Microservicios con Spring Boot**

---

## 📋 Descripción
Microservicio RESTful para la gestión de productos en una plataforma de e-commerce.  
Implementado con Java 17 + Spring Boot 3.2 + H2 (base de datos en memoria).

---

## 🚀 Cómo Ejecutar

### Prerrequisitos
- Java 17+
- Maven 3.8+

### Pasos
```bash
# 1. Clonar/descomprimir el proyecto
cd productos-microservicio

# 2. Compilar
mvn clean install

# 3. Ejecutar
mvn spring-boot:run

# El servicio estará disponible en: http://localhost:8080
```

---

## 📡 Endpoints de la API

| Método | URL | Descripción |
|--------|-----|-------------|
| `GET`  | `/api/v1/productos` | Listar todos los productos |
| `POST` | `/api/v1/productos` | Crear nuevo producto |
| `GET`  | `/api/v1/productos/{id}` | Obtener producto por ID |
| `PUT`  | `/api/v1/productos/{id}` | Actualizar producto |
| `DELETE` | `/api/v1/productos/{id}` | Eliminar producto (lógico) |
| `GET`  | `/api/v1/productos/buscar?nombre=` | Buscar por nombre |
| `GET`  | `/api/v1/productos/categoria/{cat}` | Filtrar por categoría |
| `GET`  | `/api/v1/productos/precio?min=&max=` | Filtrar por rango de precio |

---

## 🧪 Pruebas con Postman / curl

### GET - Listar Productos
```bash
curl -X GET http://localhost:8080/api/v1/productos
```

### POST - Crear Producto
```bash
curl -X POST http://localhost:8080/api/v1/productos \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Monitor Samsung 32\"",
    "descripcion": "Monitor 4K con 144Hz",
    "precio": 599.99,
    "stock": 25,
    "categoria": "Monitores"
  }'
```

### GET - Obtener por ID
```bash
curl -X GET http://localhost:8080/api/v1/productos/1
```

### PUT - Actualizar
```bash
curl -X PUT http://localhost:8080/api/v1/productos/1 \
  -H "Content-Type: application/json" \
  -d '{
    "nombre": "Monitor Samsung 32\" Actualizado",
    "descripcion": "Descripción actualizada",
    "precio": 549.99,
    "stock": 30,
    "categoria": "Monitores"
  }'
```

### DELETE - Eliminar
```bash
curl -X DELETE http://localhost:8080/api/v1/productos/1
```

---

## 🗄️ Consola H2 (Base de Datos)
Acceder en: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:productosdb`
- **Usuario**: `sa`
- **Contraseña**: *(vacía)*

---

## 🏗️ Estructura del Proyecto

```
src/main/java/com/ecommerce/productos/
├── ProductosApplication.java       # Punto de entrada
├── DataInitializer.java            # Datos de prueba
├── controller/
│   └── ProductoController.java     # Endpoints REST
├── service/
│   └── ProductoService.java        # Lógica de negocio
├── repository/
│   └── ProductoRepository.java     # Acceso a datos (JPA)
├── model/
│   └── Producto.java               # Entidad JPA
├── dto/
│   ├── ProductoRequestDTO.java     # Entrada
│   ├── ProductoResponseDTO.java    # Salida
│   └── ApiResponseDTO.java         # Wrapper respuesta
└── exception/
    ├── ProductoNotFoundException.java
    └── GlobalExceptionHandler.java
```

---

## 📦 Tecnologías
- **Java 17** + **Spring Boot 3.2**
- **Spring Data JPA** (ORM)
- **H2 Database** (en memoria)
- **Lombok** (reducción boilerplate)
- **Bean Validation** (jakarta.validation)
- **JUnit 5** + **Mockito** (testing)

---

## 🔎 Justificación Microservicio vs Monolito

| Criterio | Monolito | Microservicio ✅ |
|----------|----------|-----------------|
| Escalabilidad | Todo o nada | Por servicio independiente |
| Despliegue | Riesgo total | Deploy aislado |
| Tecnología | Única stack | Libre por servicio |
| Fallas | Caída total | Falla aislada |
| Equipo | Acoplado | Equipos autónomos |
