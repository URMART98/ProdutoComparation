
# Compare Productos

API REST construida con Spring Boot y WebFlux para comparar productos seleccionados por el usuario. Esta aplicación carga productos desde un archivo JSON y permite obtener todos los productos, buscar por ID y comparar múltiples productos por una lista de IDs.

---

## 🚀 Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring WebFlux
- Maven
- JUnit 5 + Mockito

---

## 📁 Estructura del proyecto

```
├── controller
│   └── ProductController.java
├── helpers
│   ├── exceptions
│   │   ├── GlobalExceptionHandler.java
│   │   ├── ProductFileReadException.java
│   │   └── ProductNotFoundException.java
│   └── HelpersToService.java
├── model
│   └── Product.java
├── service
│   ├── IProductService.java
│   └── ProductService.java
├── resources
│   └── products.json
└── OddNumbersApplication.java
```

---

## 📦 Requisitos

- Java 17+
- Maven 3.8+

---

## ▶️ Cómo ejecutar
En la ruta raiz del proyecto ejecuta.
```bash
mvn spring-boot:run
```

---

## 📌 Endpoints principales

### Obtener todos los productos

`GET /api/products`

📤 Respuesta:
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "price": 1200.0,
    "description": "Portátil de alto rendimiento",
    "image": "https://example.com/laptop.png",
    "specs": {
      "RAM": "16GB",
      "CPU": "Intel i7"
    }
  }
]
```

### Obtener producto por ID

`GET /api/products/{id}`

📤 Respuesta:
```json
{
  "id": 1,
  "name": "Laptop",
  "price": 1200.0,
  "description": "Portátil de alto rendimiento",
  "image": "https://example.com/laptop.png",
  "specs": {
    "RAM": "16GB",
    "CPU": "Intel i7"
  }
}
```

### Comparar productos

`POST /api/products/compare`

📥 Cuerpo:
```json
{
  "ids": ["1", "3"]
}
```

📤 Respuesta:
```json
[
  {
    "id": 1,
    "name": "Laptop",
    "price": 1200.0
  },
  {
    "id": 3,
    "name": "Monitor",
    "price": 300.0
  }
]
```

---

## ⚠️ Manejo de errores

### Producto no encontrado
```json
{
  "error": "Producto no encontrado",
  "message": "Producto con ID 99 no encontrado"
}
```

### Error al leer archivo
```json
{
  "error": "Error al leer el archivo de productos",
  "message": "No se pudo leer el archivo de productos"
}
```

---

## 🧪 Pruebas

```bash
mvn test
```

- Se utilizan JUnit 5 y Mockito
- Se prueban los métodos del servicio: getAllProducts, getProductById, compareProducts
- Se simulan errores de lectura y búsqueda

---

## 🧭 Arquitectura

```
[Controller] → [Service] → [Helpers] → [products.json]
```

- El controlador recibe las peticiones HTTP
- El servicio maneja la lógica de negocio
- Los helpers transforman datos y validan entradas
- Los productos se cargan desde un archivo JSON

