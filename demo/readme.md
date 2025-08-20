ForoHub - API REST Spring Boot
Descripción del Proyecto
ForoHub es una API REST desarrollada con Spring Boot que permite gestionar tópicos en un foro de discusión. Incluye autenticación JWT, validación de datos, migraciones con Flyway y una base de datos MySQL containerizada con Docker.

🛠️ Tecnologías Utilizadas
Java 17

Spring Boot 3.2.5

Maven 4.0.0

MySQL 8.0

Docker & Docker Compose

Spring Security con JWT

Flyway Migration

Spring Data JPA

Lombok

Validation API

📋 Prerrequisitos
Java JDK 17 o superior

Maven 4.0.0 o superior

Docker y Docker Compose

VS Code (recomendado) con extensiones:

Extension Pack for Java

Spring Boot Extension Pack

Docker

Flyway

🚀 Configuración y Ejecución
1. Clonar y preparar el proyecto
bash
git clone <url-del-repositorio>
cd forohub
2. Iniciar la base de datos con Docker
bash
docker-compose up -d
3. Compilar y ejecutar la aplicación
bash
./mvnw clean install
./mvnw spring-boot:run
4. Acceder a la aplicación
La API estará disponible en: http://localhost:8080

🔌 Endpoints de la API
Autenticación
POST /login - Autenticación de usuarios

Tópicos (requieren autenticación)
GET /topicos - Lista todos los tópicos (con paginación)

GET /topicos/{id} - Obtiene un tópico específico

POST /topicos - Crea un nuevo tópico

PUT /topicos/{id} - Actualiza un tópico existente

DELETE /topicos/{id} - Elimina un tópico

🔐 Autenticación
La API utiliza JWT (JSON Web Tokens) para autenticación. Para acceder a los endpoints protegidos:

Obtén un token mediante POST /login con credenciales válidas

Incluye el token en las cabeceras de las solicitudes:

text
Authorization: Bearer <tu-token>