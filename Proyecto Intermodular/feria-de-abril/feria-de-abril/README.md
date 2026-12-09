# Feria de Abril

Aplicación web sobre la Feria de Abril de Sevilla que reúne en un solo sitio la información del Real: casetas, atracciones, mapas interactivos de calles y sectores, noticias, gestión de socios y el foro de cada caseta.

Proyecto Intermodular de 2º DAW — I.E.S. Velázquez — Laura Calle Anguita.

## Estructura del repositorio

```
feria-de-abril/
├── backend/    API REST con Spring Boot
├── frontend/   Aplicación web con Angular
├── README.md
└── .gitignore
```

## Tecnologías

| Parte      | Tecnología                                                   |
|------------|--------------------------------------------------------------|
| Front-end  | Angular 22 (TypeScript, SCSS)                                |
| Back-end   | Spring Boot 4.2 (Java 21, Maven): Spring Web, Spring Data JPA, Validation, DevTools |
| Base datos | MariaDB                                                      |

## Requisitos previos

- JDK 21
- Node.js (versión LTS) y npm
- Angular CLI: `npm install -g @angular/cli`
- MariaDB en marcha
- Git

## Ejecutar el back-end

1. Crea en MariaDB una base de datos vacía llamada `feria_db`.
2. En `backend/src/main/resources/`, copia `application-local.properties.example` como `application-local.properties` y escribe tu usuario y tu contraseña de MariaDB.
3. Desde la carpeta `backend`:

   ```
   ./mvnw spring-boot:run        # Linux / macOS
   .\mvnw spring-boot:run        # Windows (PowerShell)
   ```

4. El servidor arranca en http://localhost:8080.

## Ejecutar el front-end

Desde la carpeta `frontend`:

```
npm install
ng serve
```

La aplicación se abre en http://localhost:4200.

## Estado

Entrega 5: configuración inicial. El front-end y el back-end funcionan por separado; todavía no están comunicados.
