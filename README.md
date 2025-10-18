# CRUD System for Property Management 
**Alumno:** Alexandra Moreno Latorre  
**Asignatura:** Arquitectura Empresarial  
**Docente:** Luis Daniel Benavides Navarro  

**Paquete:** com.example.secureapi  
**Objetivo:** construir una aplicación web empresarial que permita:

- Gestionar propiedades inmobiliarias mediante operaciones CRUD completas (Create, Read, Update, Delete).  
- Conectar un frontend HTML + JavaScript con un backend REST desarrollado en Spring Boot.  
- Implementar persistencia de datos con JPA y base de datos embebida H2.  
- Validar funcionamiento local y preparar estructura para futura integración con AWS.

---

## 📑 Tabla de contenidos
- [Descripción general](#-descripción-general)
- [Características](#-características)
- [Requisitos](#-requisitos)
- [Compilar y ejecutar](#-compilar-y-ejecutar)
- [Imágenes con resultados](#-imágenes-con-resultados)
- [Estructura del proyecto](#-estructura-del-proyecto)
- [Conclusiones](#-conclusiones)
- [Contacto](#-contacto)

---

## 📌 Descripción general

Proyecto que implementa un **sistema CRUD de gestión de propiedades** inmobiliarias utilizando **Spring Boot 3**, **Spring Data JPA** y **una base de datos H2 en memoria**.

El sistema se complementa con un **frontend en HTML + JavaScript** que consume la API REST mediante `fetch()`, permitiendo crear, listar, editar y eliminar propiedades en tiempo real.

Aunque el despliegue en AWS no fue completado, el sistema fue **compilado, configurado y probado exitosamente de forma local**, demostrando la arquitectura y el flujo completo de datos entre cliente y servidor.

---

## ⚙️ Características

### 🧩 Backend — Spring Boot + JPA
- API REST en `http://localhost:8080/api/properties`.
- Mapeo de entidades con `@Entity` y persistencia en **H2 Database**.
- Controlador REST con endpoints para CRUD completo.
- Validación de entradas y manejo de errores.
- Configuración de seguridad deshabilitada para entorno local.


### 🌐 Frontend — HTML + JavaScript
- Formulario para ingresar propiedades.
- Tabla dinámica que muestra los registros actuales.
- Botones para **Editar**, **Eliminar** y **Guardar**.
- Validaciones de campos vacíos o incorrectos.
- Comunicación con el backend mediante `fetch()` (API REST).


---

## 🖥️ Requisitos

- **Java 17** (o superior)  
- **Maven 3.6+**  
- **Python 3+** (para levantar servidor HTTP del frontend)  
- **IDE recomendado:** IntelliJ IDEA, VSCode o NetBeans  

---

## 👟 Compilar y ejecutar

### 🔹 Backend (API REST)

1. Abrir terminal:
 ```bash
 cd api
 mvn spring-boot:run
  ```

Esperar hasta ver:

 ```bash
Tomcat started on port 8080 (http)
Started SecureApiApplication...
 ```
Probar en navegador:

 ```bash
http://localhost:8080/api/properties
 ```
→ Respuesta esperada: []

🔹 Frontend (HTML + JS)

En otra terminal:
 ```bash
cd web
python -m http.server 5500
 ```
Abrir navegador:
 ```bash
http://localhost:5500
 ```

Llenar el formulario con los datos de prueba y pulsar Guardar.
Verás el registro reflejado en la tabla.

--- 
## 🖼️ Imágenes con resultados

Ejecución local del CRUD funcionando:

🔸 Backend (API REST activa)
![alt text](image.png)


🔸 Frontend (interfaz web)
![alt text](image-1.png)

![alt text](image-2.png)

🔸 Conectando con AWS
![alt text](image-3.png)

![alt text](image-4.png)

![alt text](image-5.png)
--- 

## 📂 Estructura del proyecto
 ```bash
CRUD_Properties_AWS/
│
├── api/
│   ├── src/main/java/com/example/secureapi/
│   │   ├── model/Property.java          # Entidad principal
│   │   ├── repo/PropertyRepository.java # Repositorio JPA
│   │   ├── service/PropertyService.java # Lógica de negocio
│   │   ├── web/PropertyController.java  # Endpoints REST
│   │   └── config/SecurityConfig.java   # Configuración de seguridad y CORS
│   ├── src/main/resources/application.yaml
│   └── pom.xml
│
├── web/
│   └── index.html                       # Interfaz HTML + JS (frontend)
│
└── README.md                            # Documento del proyecto
 ```


## 🧠 Conclusiones
El proyecto cumple los objetivos académicos del taller de Arquitectura Empresarial al integrar correctamente las capas presentación – lógica – persistencia bajo una arquitectura modular y extensible.

A pesar de no haber logrado la conexión con AWS, el sistema:

Se compila y ejecuta sin errores localmente.

Expone una API REST funcional.

Persiste datos mediante JPA/H2.

Conecta exitosamente con un frontend HTML/JS.

Está preparado para despliegue en la nube sin modificaciones de código.

---

## 📧 Contacto
Alexandra Moreno Latorre  
Estudiante de Ingeniería de Sistemas  
Universidad Escuela Colombiana de 
Ingeniería Julio Garavito   
📩 alexandra.moreno-l@mail.escuelaing.edu.co