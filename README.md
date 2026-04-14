# OptiAgenda

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2-brightgreen?style=flat-square&logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring%20Security-JWT-brightgreen?style=flat-square&logo=springsecurity)
![MySQL](https://img.shields.io/badge/MySQL-8.0-blue?style=flat-square&logo=mysql)
![Swagger](https://img.shields.io/badge/Swagger-OpenAPI%203-85EA2D?style=flat-square&logo=swagger)

API REST para sistema de agendamiento de citas desarrollada con **Java 17 + Spring Boot 3 + JWT + MySQL**. Permite gestionar citas entre clientes y profesionales con autenticacion basada en roles.

---

## Caracteristicas

- Autenticacion y autorizacion con JWT
- Roles: `ADMIN`, `PROFESSIONAL`, `CLIENT`
- CRUD completo de citas con control de acceso por rol
- Validacion de conflictos de horario
- Documentacion interactiva con Swagger UI
- Manejo global de excepciones

---

## Tecnologias

| Tecnologia | Version | Uso |
|---|---|---|
| Java | 17 | Lenguaje principal |
| Spring Boot | 3.2 | Framework backend |
| Spring Security | 6 | Autenticacion y autorizacion |
| JWT (jjwt) | 0.12.3 | Tokens de acceso |
| Spring Data JPA | 3.2 | Acceso a datos |
| MySQL | 8.0 | Base de datos |
| Gradle | 8 | Gestion de dependencias |
| Springdoc OpenAPI | 2.3 | Documentacion Swagger |
| Lombok | - | Reduccion de boilerplate |

---

## Endpoints principales

### Autenticacion (publico)
| Metodo | Endpoint | Descripcion |
|--------|----------|-------------|
| POST | `/api/auth/register` | Registrar usuario |
| POST | `/api/auth/login` | Iniciar sesion, obtener JWT |

### Citas (requiere JWT)
| Metodo | Endpoint | Rol requerido | Descripcion |
|--------|----------|--------------|-------------|
| POST | `/api/appointments` | CLIENT | Crear cita |
| GET | `/api/appointments/my` | Todos | Ver mis citas |
| GET | `/api/appointments` | ADMIN | Ver todas las citas |
| PATCH | `/api/appointments/{id}/status` | Owner / ADMIN | Actualizar estado |
| DELETE | `/api/appointments/{id}` | Owner / ADMIN | Eliminar cita |

### Usuarios (requiere JWT)
| Metodo | Endpoint | Rol requerido | Descripcion |
|--------|----------|--------------|-------------|
| GET | `/api/users/me` | Todos | Ver mi perfil |
| GET | `/api/users/professionals` | Todos | Listar profesionales |
| GET | `/api/users` | ADMIN | Listar todos los usuarios |

---

## Estados de una cita

```
PENDING → CONFIRMED → COMPLETED
                ↘ CANCELLED
```

---

## Instalacion y ejecucion

### Requisitos
- Java 17+
- MySQL 8+

### Pasos

```bash
# Clonar el repositorio
git clone https://github.com/leonardeco/OptiAgenda.git
cd OptiAgenda

# Configurar variables de entorno (opcional, tiene valores por defecto para desarrollo)
export DB_USERNAME=root
export DB_PASSWORD=tu_password

# Ejecutar
./gradlew bootRun
```

La API estara disponible en: `http://localhost:8080`

Documentacion Swagger: `http://localhost:8080/swagger-ui.html`

---

## Estructura del proyecto

```
src/main/java/com/optiagenda/
├── config/
│   ├── GlobalExceptionHandler.java   # Manejo centralizado de errores
│   ├── SecurityConfig.java           # Configuracion Spring Security
│   └── SwaggerConfig.java            # Configuracion OpenAPI
├── controller/
│   ├── AuthController.java           # Registro y login
│   ├── AppointmentController.java    # CRUD de citas
│   └── UserController.java           # Gestion de usuarios
├── dto/
│   ├── request/                      # DTOs de entrada
│   └── response/                     # DTOs de salida
├── entity/
│   ├── User.java                     # Entidad usuario
│   ├── Appointment.java              # Entidad cita
│   ├── Role.java                     # Enum: ADMIN, PROFESSIONAL, CLIENT
│   └── AppointmentStatus.java        # Enum: PENDING, CONFIRMED, CANCELLED, COMPLETED
├── repository/
│   ├── UserRepository.java
│   └── AppointmentRepository.java
├── security/
│   ├── JwtService.java               # Generacion y validacion de tokens
│   └── JwtAuthFilter.java            # Filtro de autenticacion
└── service/
    ├── AuthService.java              # Logica de autenticacion
    └── AppointmentService.java       # Logica de negocio de citas
```

---

## Autor

**Leonardo Guzman**
- GitHub: [@leonardeco](https://github.com/leonardeco)
- LinkedIn: [linkedin.com/in/leonardo-guzman-t](https://linkedin.com/in/leonardo-guzman-t)
