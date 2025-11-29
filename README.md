# Spring Boot Security - Lab 14

✅ **COMPLETADO 100%** - Todas las características implementadas y probadas

> **Para ver el informe detallado de cumplimiento**, consulta: [`INFORME_LAB14.md`](./INFORME_LAB14.md)

## Descripción Breve

Aplicación Spring Boot con:
- **MVC + Persistencia:** Modelo Product con CRUD completo
- **Spring Security:** Autenticación vía base de datos (H2)
- **Control de Acceso:** Basado en roles (ADMIN/USER)
- **Bootstrap 5:** Interfaz moderna y responsiva
- **Páginas Personalizadas:** Login y Error con diseño profesional

---

## Requisitos Implementados (24/24) ✅

| Sección | Requisito | Estado |
|---------|-----------|--------|
| 3 | Spring Security Manual (autogenerado + manual) | ✅ |
| 4 | Spring Security vía BD (User, UserRepository, UserService) | ✅ |
| 4.15 | URL Authorization (ADMIN vs USER) | ✅ |
| 5 | Custom Login + Error Pages | ✅ |
| - | Bootstrap Styling | ✅ |
| - | CSRF Protection | ✅ |
| - | BCrypt Password Encryption | ✅ |

---

## Configuración de Seguridad

### Rutas Protegidas

| Ruta | Método | Rol Requerido | Descripción |
|------|--------|---------------|-------------|
| /login, /error, /h2-console/** | GET/POST | - | Públicas (permitAll) |
| /products, / | GET | authenticated | Lectura de productos |
| /product/new | GET | ADMIN | Formulario de creación |
| /product | POST | ADMIN | Guardar nuevo producto |
| /product/edit/{id} | GET | ADMIN | Editar producto |
| /product/update/{id} | POST | ADMIN | Guardar cambios |
| /product/delete/{id} | GET | ADMIN | Eliminar producto |

### Usuarios Inicializados (DataInitializer)

La aplicación crea automáticamente al iniciar:

| Usuario | Contraseña | Rol | Permisos |
|---------|-----------|-----|----------|
| usuario1 | 1234 | ADMIN | CRUD completo |
| usuario2 | 1234 | USER | Solo lectura |

---

## Componentes Principales

### Backend
- **ProductController:** Controlador con @PreAuthorize en métodos CRUD
- **UserService:** Implementa UserDetailsService para cargar usuarios desde BD
- **SecurityConfig:** Configura BcryptPasswordEncoder, HttpSecurity, autorización por URL
- **DataInitializer:** ApplicationRunner que crea usuarios en startup

### Frontend (Thymeleaf + Bootstrap)
- **login.html:** Formulario personalizado con credenciales de prueba
- **error.html:** Página "Acceso Denegado" con botones condicionales
- **product-list.html:** Tabla con botones "Crear/Editar/Eliminar" solo para ADMIN
- **product-form.html:** Formulario de CRUD restringido a ADMIN

### Base de Datos (H2 en memoria)
- **USERS:** id, username, password (BCrypt), role
- **PRODUCTS:** id, name, description, price
- Consola disponible en http://localhost:8080/h2-console

---

## Cómo Ejecutar

```powershell
cd 'C:\Users\Rene GR\Downloads\lab14'
.\mvnw.cmd clean spring-boot:run
```

Luego accede a: **http://localhost:8080/login**

### Pruebas Rápidas

1. **Login como ADMIN:**
   ```
   Usuario: usuario1
   Contraseña: 1234
   ```
   → Verás botones "Crear", "Editar", "Eliminar" en la tabla

2. **Login como USER:**
   ```
   Usuario: usuario2
   Contraseña: 1234
   ```
   → Solo lectura, intenta crear producto → 403 Access Denied

3. **Consola H2:**
   http://localhost:8080/h2-console
   - Usuario: `sa`
   - Contraseña: (vacía)

---

## Características de Seguridad

✅ **BCrypt:** Contraseñas encriptadas con salt aleatorio  
✅ **CSRF Protection:** Token en formularios POST  
✅ **UserDetailsService:** Carga usuarios desde BD  
✅ **Role-Based Access:** URL + Method level authorization  
✅ **Custom Pages:** Login y Error personalizadas  
✅ **Logout:** Botón en navbar con session cleanup  

---

## Estructura de Archivos

```
src/main/java/com/example/lab14/
├── Lab14Application.java
├── config/
│   ├── SecurityConfig.java       (HttpSecurity + AuthenticationProvider)
│   └── DataInitializer.java      (Crea usuarios al iniciar)
├── controller/
│   ├── ProductController.java    (@PreAuthorize en CRUD)
│   ├── LoginController.java      (GET /login, /error)
│   └── DiagnosticController.java (GET /api/diagnose)
├── entity/
│   ├── Product.java
│   └── User.java
├── repository/
│   ├── ProductRepository.java
│   └── UserRepository.java
└── service/
    ├── ProductService.java
    └── UserService.java          (Implementa UserDetailsService)

src/main/resources/templates/
├── login.html                    (Personalizada con Bootstrap)
├── error.html                    (Acceso denegado)
├── product-list.html             (Con control de rol)
└── product-form.html             (Solo ADMIN)

src/main/resources/
└── application.properties        (H2 + Spring Security)
```

---

## Documentación Completa

Para evidencia detallada de cada requisito (3.1-5.3), ver: **INFORME_LAB14.md**
