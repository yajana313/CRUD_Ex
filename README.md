# gvp-spring-boot-unit2 — GVP Book Store API

A single Spring Boot app built to walk through the full **Unit 2** syllabus
(Spring Core, Spring Boot, Spring MVC), using a Book Store as the running example.
No database — all data lives in memory and is seeded at startup. Swagger UI is included.

## Run it

```bash
mvn spring-boot:run
```

- App: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI JSON: http://localhost:8080/v3/api-docs

Switch profiles: `mvn spring-boot:run -Dspring-boot.run.arguments=--spring.profiles.active=prod`

## Try the API

```bash
curl http://localhost:8080/api/v1/categories
curl http://localhost:8080/api/v1/books
curl "http://localhost:8080/api/v1/books?categoryId=3&inStock=true"
curl http://localhost:8080/api/v1/books/1

curl -X POST http://localhost:8080/api/v1/books -H "Content-Type: application/json" -d '{
  "title": "Effective Java", "author": "Joshua Bloch", "isbn": "9780134685991",
  "categoryId": 3, "price": 45.00, "stock": 10, "publishedDate": "2018-01-06"
}'

# Validation error demo (missing/invalid fields)
curl -X POST http://localhost:8080/api/v1/books -H "Content-Type: application/json" -d '{}'

# 404 demo
curl http://localhost:8080/api/v1/books/999

# Spring Core demos
curl http://localhost:8080/api/v1/demo/beans/scopes
curl http://localhost:8080/api/v1/demo/beans/greeting?name=Jahnvi
curl "http://localhost:8080/api/v1/demo/beans/notify?channel=email"
curl http://localhost:8080/api/v1/demo/env
```

## Where each syllabus topic lives

### 2.1 Spring Core
| Topic | File |
|---|---|
| IoC / DI overview | `beans/GreetingClientConstructor.java`, `beans/GreetingClientField.java` |
| Constructor vs Field Injection | same two files — read the class Javadoc for the trade-offs |
| Spring Beans (`@Component`/`@Service`/`@Repository`) | `beans/*`, `service/*Impl.java`, `repository/*Repository.java` |
| Bean Scopes (singleton/prototype/request) | `beans/SingletonScopedBean.java`, `PrototypeScopedBean.java`, `RequestScopedBean.java` — see them live via `GET /api/v1/demo/beans/scopes` |
| Bean Lifecycle (`@PostConstruct`/`@PreDestroy`, `InitializingBean`/`DisposableBean`, `@Bean(initMethod=,destroyMethod=)`) | `beans/LifecycleDemoBean.java`, `beans/ResourcePoolBean.java` + `config/AppConfig.java` |
| Spring Annotations (`@Autowired`, `@Qualifier`, `@Value`, `@Profile`) | throughout `beans/*`, `controller/EnvironmentController.java` |
| Configuration Classes (`@Configuration`, `@Bean`) | `config/AppConfig.java`, `config/SwaggerConfig.java` |

### 2.2 Spring Boot Development
| Topic | File |
|---|---|
| Auto Configuration | no code needed — `spring-boot-starter-web` on the classpath auto-configures the embedded Tomcat server, DispatcherServlet, and Jackson; see `pom.xml` |
| Starter Dependencies | `pom.xml` (`spring-boot-starter-web`, `-validation`, `springdoc-openapi`) |
| `application.properties` | `src/main/resources/application.properties` |
| Profiles | `application-dev.properties`, `application-prod.properties`, `beans/DevWelcomeMessageProvider.java`, `beans/ProdWelcomeMessageProvider.java` |
| Environment Properties | `config/AppProperties.java` (`@ConfigurationProperties`), `controller/EnvironmentController.java` (`Environment`, `@Value`) |
| Logging | SLF4J `Logger` used in every service/runner/exception handler class; levels configured in `application.properties` |
| `CommandLineRunner` | `runner/DataSeeder.java` (`@Order(1)`), `runner/StartupInfoLogger.java` (`@Order(2)`) |

### 2.3 Spring MVC
| Topic | File |
|---|---|
| Architecture (DispatcherServlet → HandlerMapping → Controller → View/ResponseBody) | conceptual — auto-configured by `spring-boot-starter-web`; controllers below are the "Controller" step |
| Controllers (`@RestController`) | `controller/BookController.java`, `controller/CategoryController.java` |
| Request Mapping (`@GetMapping`/`@PostMapping`/`@PutMapping`/`@DeleteMapping`) | `controller/BookController.java` |
| Request Parameters (`@RequestParam`) | `BookController.getAllBooks(categoryId, inStock)` |
| Path Variables (`@PathVariable`) | `BookController.getBookById(id)` |
| Request Body / Response Body (`@RequestBody`, `ResponseEntity`) | `BookController.createBook`, `model/dto/ApiResponse.java` |
| Validation (`@Valid`, Bean Validation annotations) | `model/dto/BookRequest.java`, `model/dto/CategoryRequest.java` |
| Exception Handling (`@RestControllerAdvice`, `@ExceptionHandler`) | `exception/GlobalExceptionHandler.java`, `exception/ResourceNotFoundException.java` |

## Notes

- No database: `repository/*Repository.java` are `ConcurrentHashMap`-backed in-memory stores,
  seeded by `DataSeeder` on startup. Restarting the app resets all data.
- Swagger is powered by `springdoc-openapi-starter-webmvc-ui`; controller/DTO annotations
  (`@Tag`, `@Operation`, `@Parameter`) enrich what you see in Swagger UI.
