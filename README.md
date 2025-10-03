# Proyecto de Automatización con Patrón Screenplay

Este proyecto utiliza el **patrón Screenplay** para automatizar pruebas de aplicaciones Front-End (UI):

- **JDK:** 17
- **Gradle:** 8.10
- **Lenguaje:** Java
- **Frameworks y librerías:** Serenity BDD, Cucumber, Selenium WebDriver

---

## 🎯 Patrón Screenplay

Screenplay es un patrón de diseño para pruebas automatizadas basado en actores que interactúan con la aplicación a través de tareas, preguntas y acciones, promoviendo código reusable, claro y mantenible.

---

## 📦 Estructura del Proyecto

```declarative
├── main
│ ├── java
│ │ └── co.com.prueba
│ │ │ ├── tasks
│ │ │ ├── questions
│ │ │ ├── interactions
│ │ │ ├── ui # Page Objects / Targets
│ │ │ 
│ │ │
│ │
│ └── resources
│ ├── config # serenity.conf, properties
│
└── test
├── java
│ └── co.com.prueba
│
│
└── resources
├── features
```
## Dependencias principales del proyecto

- Serenity Core
- Serenity Screenplay
- Serenity Screenplay WebDriver
- Serenity Rest Assured
- Serenity Cucumber
- Cucumber Java
- Cucumber JUnit Platform Engine
- Selenium Java
- Rest Assured
- AssertJ (para aserciones)
- JUnit Jupiter API y Engine  

## Cómo ejecutar las pruebas

```
./gradlew clean test
```
