# Backend - Sistema de Control de Rescate y Adopción Animal

API RESTful desarrollada con **Java**, **Spring Boot**, **Spring Data JPA**, **Jakarta Validation** y base de datos **H2** para gestionar los reportes y seguimiento de animales rescatados.

## Requisitos previos
- **Java JDK:** Versión 21 LTS o superior
- **Maven:** Incluido en el proyecto mediante el wrapper (`./mvnw` en Linux/macOS o `.\mvnw.cmd` en Windows)
- **Cliente HTTP:** Postman, Insomnia o cURL para pruebas de endpoints

## Dependencias principales (`pom.xml`)
- `spring-boot-starter-web`: Exposición de servicios web RESTful y manejo de peticiones HTTP/JSON.
- `spring-boot-starter-data-jpa`: Persistencia de datos y mapeo objeto-relacional (ORM) con Hibernate.
- `com.h2database:h2`: Base de datos relacional en memoria para pruebas locales rápidas.
- `spring-boot-starter-validation`: Validación de integridad de datos mediante anotaciones Jakarta (`@Valid`, `@NotBlank`).

## Estructura del proyecto
```text
refugio-backend/
├── src/main/java/com/utm/refugio_backend/
│   ├── controller/
│   │   └── RescateController.java   # Endpoints CRUD (/api/rescates)
│   ├── model/
│   │   └── Rescate.java             # Entidad JPA mapeada a la tabla "rescates"
│   ├── repository/
│   │   └── RescateRepository.java   # Interfaz JpaRepository
│   └── RefugioBackendApplication.java
├── src/main/resources/
│   └── application.properties       # Configuración de puerto y conexión H2
├── pom.xml
└── README.md
```

## Cómo ejecutar el proyecto localmente
1. Abrir una terminal dentro de la carpeta `refugio-backend`.
2. Ejecutar el servidor local según su sistema operativo:
   - **En Windows (PowerShell / CMD):**
     ```bash
     .\mvnw.cmd spring-boot:run
     ```
   - **En Git Bash / Linux / macOS:**
     ```bash
     ./mvnw spring-boot:run
     ```
3. El servidor iniciará en `http://localhost:8080`.

## Consola Base de Datos H2
- **URL:** `http://localhost:8080/h2-console`
- **JDBC URL:** `jdbc:h2:mem:rescatesdb`
- **User Name:** `sa`
- **Password:** *(dejar en blanco)*

## Endpoints disponibles (`/api/rescates`)

| Método | Ruta | Descripción | Código esperado |
| :--- | :--- | :--- | :---: |
| `GET` | `/api/rescates` | Lista todos los rescates registrados | `200 OK` |
| `GET` | `/api/rescates/{id}` | Obtiene un rescate específico por su ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/rescates` | Registra un nuevo rescate | `201 Created` / `400 Bad Request` |
| `PUT` | `/api/rescates/{id}` | Actualiza los datos o el estado de un rescate existente | `200 OK` / `404 Not Found` |
| `DELETE` | `/api/rescates/{id}` | Elimina un rescate por su ID | `204 No Content` / `404 Not Found` |

### Ejemplo de cuerpo JSON (`POST` / `PUT`)
```json
{
  "titulo": "Cachorro rescatado en el parque central",
  "descripcion": "Perro mestizo de 3 meses con pata lastimada",
  "categoria": "Perro",
  "urgencia": "Alta",
  "estado": "Rescatado"
}
```

## Pruebas realizadas
Todos los endpoints fueron verificados mediante **Postman**, validando la creación de registros (`201 Created`), consultas generales e individuales (`200 OK`), rechazo de campos vacíos (`400 Bad Request`), actualización de estado (`200 OK`) y eliminación (`204 No Content`).
### Capturas de evidencia (Pruebas CRUD en Postman)

**1. Registro de nuevo rescate (`POST /api/rescates` — `201 Created`)**
![Prueba POST Postman](docs/post_creado.png)

**2. Listado de rescates (`GET /api/rescates` — `200 OK`)**
![Prueba GET Postman](docs/get_lista.png)

**3. Validación de campo obligatorio (`POST /api/rescates` — `400 Bad Request`)**
![Prueba Validación 400 Postman](docs/post_validacion.png)

**4. Actualización de estado (`PUT /api/rescates/1` — `200 OK`)**
![Prueba PUT Postman](docs/put_actualizado.png)

**5. Eliminación de registro (`DELETE /api/rescates/1` — `204 No Content`)**
![Prueba DELETE Postman](docs/delete_eliminado.png)