# Microservicio de Películas - Semana 7

**Estudiante:** Matias Muñoz  
**Institución:** Duoc UC  
**Ramo:** Desarrollo Fullstack I (DSY2201)  
**Actividad:** Exp3 - Semana 7  

---

## Descripción

Microservicio REST desarrollado con **Spring Boot** que gestiona información básica sobre películas. Incluye CRUD completo, documentación mediante **HATEOAS** y pruebas unitarias en las capas Service, Controller y Repository.

---

## Tecnologías utilizadas

| Tecnología | Versión |
|-----------|---------|
| Java | 17+ |
| Spring Boot | 3.2.5 |
| Spring Data JPA | 3.2.5 |
| Spring HATEOAS | 3.2.5 |
| H2 Database | En memoria |
| Lombok | - |
| JUnit 5 | 5.10+ |
| Mockito | - |
| Maven | 3.9+ |

---

## Estructura del proyecto

```
peliculas-semana7/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   ├── java/com/microservicio/peliculas/
    │   │   ├── PeliculasApplication.java       # Clase principal
    │   │   ├── model/
    │   │   │   └── Pelicula.java               # Entidad JPA
    │   │   ├── repository/
    │   │   │   └── PeliculaRepository.java     # Repositorio JPA
    │   │   ├── service/
    │   │   │   └── PeliculaService.java        # Lógica de negocio
    │   │   └── controller/
    │   │       └── PeliculaController.java     # Endpoints REST + HATEOAS
    │   └── resources/
    │       ├── application.properties          # Configuración
    │       └── data.sql                        # Datos iniciales
    └── test/
        └── java/com/microservicio/peliculas/
            ├── PeliculasApplicationTest.java
            ├── controller/
            │   └── PeliculaControllerTest.java # 7 pruebas unitarias
            ├── service/
            │   └── PeliculaServiceTest.java    # 7 pruebas unitarias
            └── repository/
                └── PeliculaRepositoryTest.java # 4 pruebas unitarias
```

---

## Endpoints disponibles

| Método | URL | Descripción |
|--------|-----|-------------|
| `GET` | `/api/peliculas` | Listar todas las películas |
| `GET` | `/api/peliculas/{id}` | Obtener película por ID |
| `POST` | `/api/peliculas` | Crear nueva película |
| `PUT` | `/api/peliculas/{id}` | Actualizar película existente |
| `DELETE` | `/api/peliculas/{id}` | Eliminar película |
| `GET` | `/api/peliculas/genero/{genero}` | Filtrar por género |
| `GET` | `/api/peliculas/buscar?titulo=xxx` | Buscar por título |

---

## HATEOAS

Cada respuesta incluye los siguientes links de navegación:

```json
{
  "id": 1,
  "titulo": "Inception",
  "_links": {
    "self":                { "href": "http://localhost:8080/api/peliculas/1" },
    "todas-las-peliculas": { "href": "http://localhost:8080/api/peliculas" },
    "actualizar":          { "href": "http://localhost:8080/api/peliculas/1" },
    "eliminar":            { "href": "http://localhost:8080/api/peliculas/1" }
  }
}
```

---

## Cómo ejecutar

### Requisitos previos
- Java 17 o superior
- Maven 3.6+

### Ejecutar la aplicación

```bash
mvn spring-boot:run
```

La aplicación estará disponible en: `http://localhost:8080`

### Consola H2 (base de datos)

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:peliculasdb`
- Usuario: `sa`
- Contraseña: *(vacía)*

---

## Ejecutar pruebas unitarias

```bash
mvn clean test
```

### Resultado esperado

```
Tests run: 19, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

| Clase de prueba | Tests |
|----------------|-------|
| `PeliculaControllerTest` | 7 |
| `PeliculaServiceTest` | 7 |
| `PeliculaRepositoryTest` | 4 |
| `PeliculasApplicationTest` | 1 |
| **Total** | **19** |

---

## Ejemplo de uso en Postman

### Crear película (POST)

**URL:** `POST http://localhost:8080/api/peliculas`

**Body (JSON):**
```json
{
  "titulo": "Dune",
  "director": "Denis Villeneuve",
  "genero": "Ciencia Ficcion",
  "anioEstreno": 2021,
  "duracionMinutos": 155,
  "sinopsis": "Paul Atreides llega al planeta Arrakis."
}
```

### Actualizar película (PUT)

**URL:** `PUT http://localhost:8080/api/peliculas/1`

**Body (JSON):**
```json
{
  "titulo": "Inception - Director Cut",
  "director": "Christopher Nolan",
  "genero": "Ciencia Ficcion",
  "anioEstreno": 2010,
  "duracionMinutos": 160,
  "sinopsis": "Version extendida del director."
}
```

---

## Pruebas unitarias implementadas

### PeliculaServiceTest (`@ExtendWith(MockitoExtension.class)`)
- `debeRetornarTodasLasPeliculas`
- `debeRetornarPeliculaPorIdExistente`
- `debeRetornarVacioCuandoIdNoExiste`
- `debeGuardarPeliculaCorrectamente`
- `debeEliminarPeliculaExistenteYRetornarTrue`
- `debeRetornarFalseAlEliminarPeliculaNoExistente`
- `debeActualizarPeliculaExistente`

### PeliculaControllerTest (`@WebMvcTest`)
- `debeRetornarListaDePeliculasConStatus200`
- `debeRetornarPeliculaPorIdConStatus200`
- `debeRetornar404CuandoPeliculaNoExiste`
- `debeCrearPeliculaYRetornarStatus201`
- `debeActualizarPeliculaYRetornarStatus200`
- `debeEliminarPeliculaYRetornarStatus204`
- `debeRetornar404AlEliminarPeliculaNoExistente`

### PeliculaRepositoryTest (`@DataJpaTest`)
- `debeGuardarYEncontrarPeliculaPorId`
- `debeBuscarPeliculasPorGenero`
- `debeBuscarPeliculaPorTituloIgnorandoMayusculas`
- `debeRetornarListaVaciaCuandoGeneroNoExiste`
