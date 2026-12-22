# CRUDconcesionario

Aplicación web CRUD para la gestión de un concesionario. Trabaja con las entidades vehículo, propietario y marca, con controladores para vehículos y propietarios, una página principal y búsqueda, vistas Thymeleaf y persistencia en MySQL a través de Spring Data JPA.

## Tecnologías

- Java 21
- Spring Boot (Spring Web, Spring Data JPA y Thymeleaf)
- MySQL
- Maven

## Cómo ejecutarlo

Requisitos: JDK 21, Maven (o el wrapper `./mvnw` incluido) y un servidor MySQL en marcha.

1. Crea en MySQL la base de datos que vayas a usar.
2. Revisa `src/main/resources/application.properties` y ajusta la URL de conexión, el usuario y la contraseña a tu entorno local. No publiques credenciales reales en el repositorio.
3. Desde la raíz del proyecto, ejecuta:

```bash
./mvnw spring-boot:run
```

4. Abre la aplicación en el navegador en `http://localhost:8080`.

## Estructura básica

```text
src/main/java/com/example/concesionario/
├── controller/   # Home, Vehiculo, Propietario y Search
├── model/        # Entidades Vehiculo, Propietario y Marca
├── repository/   # Repositorios JPA
└── ConcesionarioApplication.java
src/main/resources/
├── templates/    # Vistas Thymeleaf y fragmentos
├── static/       # Recursos estáticos
└── application.properties
```

## Nota

Proyecto de aprendizaje desarrollado durante el ciclo de Desarrollo de Aplicaciones Multiplataforma (DAM), orientado a practicar Spring Boot, JPA, relaciones entre entidades y el patrón MVC con Thymeleaf.
