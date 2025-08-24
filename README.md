
# ms-domain-user

API RESTful Ejercicio técnico Java - Nisum Latam con **arquitectura hexagonal**, **H2**, **JPA**, **JWT**, **Swagger**
- `name`, `email`, `password` **obligatorios**
- `phones` **obligatorio** con **mínimo 1**
- Regex de `email` y `password` **configurables** en `application.yml`
- Error uniforme: `{"mensaje":"..."}`

# 🚀 Guía rápida: levantar el proyecto en local (ms-domain-user)

## 🚧 Requisitos mínimos

**Stack objetivo**
- **Java 21 (JDK 21)**  
  Verifica: `java -version` → debe mostrar 21.x
- **Maven 3.9+** (o usa `./mvnw` si el repo incluye wrapper)  
  Verifica: `mvn -v`
- **Git** para clonar el repo
- **Conexión a Internet** para descargar dependencias
- **Puerto 8080 libre** (puedes cambiarlo con `server.port`)

> No necesitas instalar BD: se usa **H2 en memoria** con JPA/Hibernate.

---

## Ejecutar
```bash
mvn clean spring-boot:run -Dspring-boot.run.profiles=dev
```

### Endpoint
**POST** `/api/v1/users`
```json
{
  "name": "Juan Rodriguez",
  "email": "juan@rodriguez.org",
  "password": "Abcdef1!",
  "phones": [
    {"number":"1234567","citycode":"1","contrycode":"57"}
  ]
}
```

- **201** creado → usuario con `id/created/modified/last_login/token/isactive`
- **409** si email duplicado → `{"mensaje":"El correo ya fue registrado"}`
- **400** si regex inválidos u otros errores de validación → `{"mensaje":"..."}`
- **415** si no es JSON → `{"mensaje":"Tipo de contenido no soportado (solo JSON)"}`

### Swagger
`http://localhost:8080/ms-domain-user/swagger-ui.html`

### Console DB H2
http://localhost:8080/ms-domain-user/h2-console

## Estructura (resumen)
- `domain` → **modelo**, **puertos**, **servicios (casos de uso)**, **excepciones**
- `adapters/in/web` → **REST Controller** + **ExceptionHandler**
- `adapters/out/jpa` → **JPA Entities/Repository/Adapter**
- `adapters/out/security` → **JWT** y **BCrypt**
- `application/dto|mapper|validation` → **DTOs**, **mappers**, **Bean Validation** (regex desde properties)
- `config` → **OpenAPI**, **UseCaseConfig**, **ValidationProperties**

## Tests
- `UserControllerTest` (WebMvc): estados 201/400/409/415 y mensajes JSON.
- `CreateUserServiceTest` (unit, puertos mockeados): duplicado/regex/ok.
- `UserRequestDTOValidationTest` (Bean Validation)
- `SpringDataUserRepositoryDataJpaTest` (@DataJpaTest con H2)

## Diagramas
`/diagrams/Diagrama de Solucion.png` → Diagrama de Solucion.

### ⚙️ Configuración de validaciones

En el archivo `src/main/resources/application.yml` puedes ajustar las expresiones regulares usadas para validar **email** y **password**:

```yaml
validation:
  email-regex: "^[\w\.-]+@[\w\.-]+\.[A-Za-z]{2,}$"
  password-regex: "^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[^\w\s]).{8,}$"
```

- **`email-regex`** → patrón de validación de correos.
    - Por defecto acepta correos con usuario y dominio simples, por ejemplo:  
      `juan@acme.com`, `ana.lopez@empresa.org`.
    - Ajusta la expresión si necesitas reglas adicionales (subdominios, dominios corporativos, TLD específicos, etc.).

- **`password-regex`** → patrón de validación de contraseñas.
    - Por defecto requiere:
        - Mínimo **1 minúscula**
        - Mínimo **1 mayúscula**
        - Mínimo **1 dígito**
        - Mínimo **1 carácter especial**
        - Longitud mínima: **8 caracteres**