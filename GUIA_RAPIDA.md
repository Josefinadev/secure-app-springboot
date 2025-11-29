# 🚀 GUÍA RÁPIDA DE INICIO

## ⚡ Comando para Ejecutar (Copia y Pega)

```powershell
cd "C:\Users\Rene GR\Downloads\lab14" ; .\mvnw.cmd clean spring-boot:run
```

---

## 🔐 Credenciales de Prueba

### Admin (Acceso Total - CRUD)
```
Usuario: usuario1
Contraseña: 1234
```

### Usuario (Solo Lectura)
```
Usuario: usuario2
Contraseña: 1234
```

---

## 🌐 URLs Importantes

| URL | Descripción |
|-----|-------------|
| http://localhost:8080/login | 🔓 Página de login |
| http://localhost:8080/products | 📋 Lista de productos (requiere autenticación) |
| http://localhost:8080/product/new | ➕ Crear producto (ADMIN only) |
| http://localhost:8080/h2-console | 🗄️ Consola de BD (usuario: sa, contraseña: vacía) |

---

## ✅ Checklist de Validación

- [ ] Aplicación inicia sin errores
- [ ] Login con usuario1/1234 funciona → Ve CRUD completo
- [ ] Login con usuario2/1234 funciona → Ve solo lectura
- [ ] Usuario2 intenta crear → Error 403 (Access Denied)
- [ ] Botón logout funciona → Vuelve a login
- [ ] Consola H2 accesible → Ve tablas USERS y PRODUCTS

---

## 📄 Documentos de Referencia

| Archivo | Contenido |
|---------|-----------|
| **README.md** | Overview del proyecto |
| **INFORME_LAB14.md** | Checklist completo de 24 requisitos |
| **PROYECTO_COMPLETADO.md** | Resumen ejecutivo y validación |
| **GUIA_RAPIDA.md** | Este archivo |

---

## 🎯 Requisitos del Lab (Resumen)

✅ **Sección 3:** Spring Security Manual (5 requisitos)  
✅ **Sección 4:** Spring Security vía BD (16 requisitos)  
✅ **Sección 5:** Custom Pages (3 requisitos)  

**Total: 24/24 COMPLETADOS**

---

## 📊 Estructura Tecnológica

- **Framework:** Spring Boot 3.5.7
- **Seguridad:** Spring Security 6.2.12 + BCrypt
- **BD:** H2 (en memoria)
- **Frontend:** Thymeleaf + Bootstrap 5
- **ORM:** Hibernate 6.6.33

---

## 🆘 Si hay problemas:

1. **Puerto 8080 en uso:**
   ```powershell
   .\mvnw.cmd clean spring-boot:run -Dserver.port=8081
   ```

2. **Limpiar caché Maven:**
   ```powershell
   .\mvnw.cmd clean install -U
   ```

3. **Verificar Java version (requiere 17+):**
   ```powershell
   java -version
   ```

---

✨ **Proyecto Completado 100% - Listo para Enviar**

