# Tasks API

API REST para gestión de tareas (CRUD), desarrollada con Spring Boot como proyecto de práctica y portfolio.

## 🚀 Tecnologías

- **Java 25**
- **Spring Boot 3.5.14**
- **Spring Data JPA** — persistencia de datos
- **H2 Database** — base de datos en memoria
- **Bean Validation** — validación de datos de entrada
- **Springdoc OpenAPI (Swagger)** — documentación interactiva
- **JUnit 5 + MockMvc** — tests automáticos
- **Maven** — gestión de dependencias

## ✨ Funcionalidades

- CRUD completo de tareas (crear, leer, actualizar, eliminar)
- Manejo correcto de códigos de estado HTTP (200, 201, 400, 404)
- Validación de datos con mensajes de error claros
- Persistencia real en base de datos
- Documentación interactiva de la API
- Suite de tests automáticos

## 📋 Endpoints

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/tasks` | Obtiene todas las tareas |
| GET | `/tasks/{id}` | Obtiene una tarea por ID |
| POST | `/tasks` | Crea una nueva tarea |
| PUT | `/tasks/{id}` | Actualiza una tarea existente |
| DELETE | `/tasks/{id}` | Elimina una tarea |

### Ejemplo de request (POST /tasks)

```json
{
    "titulo": "Aprender Spring Boot",
    "completada": false
}
```

### Ejemplo de response (201 Created)

```json
{
    "id": 1,
    "titulo": "Aprender Spring Boot",
    "completada": false
}
```

### Ejemplo de error de validación (400 Bad Request)

```json
{
    "titulo": "El título no puede estar vacío"
}
```

## ⚙️ Cómo ejecutar el proyecto

1. Cloná el repositorio:
```bash
git clone https://github.com/juannazar26/tasks-api-spring-boot.git
```

2. Entrá a la carpeta del proyecto:
```bash
cd tasks-api-spring-boot
```

3. Ejecutá la aplicación con Maven:
```bash
./mvnw spring-boot:run
```

4. La API va a estar disponible en:
http://localhost:8080


## 📖 Documentación interactiva (Swagger)

Con la aplicación corriendo, accedé a:

http://localhost:8080/swagger-ui/index.html

Ahí podés ver y probar todos los endpoints directamente desde el navegador.

## 🧪 Tests

El proyecto incluye tests automáticos con JUnit y MockMvc que cubren:
- Obtención de tareas
- Creación de tareas (casos válidos e inválidos)
- Manejo de tareas inexistentes (404)

Para correrlos:
```bash
./mvnw test
```

## 👤 Autor

**Juan Cruz Nazar**
[GitHub](https://github.com/juannazar26)
