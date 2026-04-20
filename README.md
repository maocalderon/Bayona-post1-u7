# Gestión de Productos — Spring Boot + Thymeleaf

Aplicación web CRUD completa para gestión de productos, desarrollada con Spring Boot 3.2.x, Thymeleaf como motor de plantillas y lista en memoria como capa de persistencia temporal.

**Estudiante:** Mauricio Calderón  
**Universidad de Santander (UDES)**  
**Programación Web — Unidad 7**


## Cómo Ejecutar

### Requisitos
- Java JDK 17 o superior
- Apache Maven 3.8+ (o usar el wrapper `mvnw` incluido)

### Pasos

```bash
# 1. Clonar el repositorio
git clone https://github.com/maocalderon/Calderon-post1-u7.git
cd Calderon-post1-u7

# 2. Ejecutar la aplicación
mvn spring-boot:run
# O con el wrapper:
./mvnw spring-boot:run

# 3. Abrir en el navegador
# http://localhost:8080/productos
```
## Funcionalidades

| Acción | Método | Ruta |
|--------|--------|------|
| Listar productos | GET | `/productos` |
| Formulario crear | GET | `/productos/nuevo` |
| Formulario editar | GET | `/productos/editar/{id}` |
| Guardar (crear/editar) | POST | `/productos/guardar` |
| Eliminar | GET | `/productos/eliminar/{id}` |

- **Patrón PRG (Post/Redirect/Get):** después de guardar o eliminar, redirige automáticamente a la lista.
- **3 productos de ejemplo** cargados al iniciar la aplicación.
- **Confirmación antes de eliminar** mediante `confirm()` en JavaScript.

---

## Capturas de Pantalla

> Agregar capturas de `http://localhost:8080/productos` y del formulario aquí.
![alt text](image.png)
![alt text](image-1.png)
![alt text](image-2.png)

## Tecnologías Usadas

- **Spring Boot 3.2.5**
- **Thymeleaf** (motor de plantillas HTML)
- **Maven** (gestor de dependencias)
- **Java 17**
