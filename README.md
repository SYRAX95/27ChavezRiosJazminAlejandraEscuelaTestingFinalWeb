# Proyecto Final de Pruebas Automatizadas con Serenity BDD
👩‍💻 **Author:** Jazmin Alejandra Chavez Rios  
🏫 Escuela de Testing - NTT DATA

Este proyecto contiene la automatización de pruebas funcionales **(Happy Path y Unhappy Path)**
para el flujo de compra del sitio web **SauceDemo**.

🔗[SauceDemo](https://www.saucedemo.com)

## 🎯 Objetivo

Validar el correcto funcionamiento del flujo de compra en SauceDemo, asegurando:

- Inicio de sesión exitoso
- Manejo correcto de errores (usuario bloqueado)
- Integridad del proceso de carrito de compras
- Validación correcta del checkout
- Confirmación exitosa de orden
- Estabilidad del flujo End to End (E2E)

## ⭐ Buenas prácticas implementadas

- Implementación del patrón Page Object Model (POM)
- Separación por capas (Page / Steps / StepDefinitions / Runner)
- Uso de anotaciones @Step para mejor trazabilidad en reportes
- Uso de WebElementFacade para manejo inteligente de waits
- Screenshots automáticos (AFTER_EACH_STEP)
- Uso de tags (@HappyPath, @UnhappyPath, @regression)
- Configuración personalizada del navegador en serenity.conf

---
## ⚙ Requisitos

- Java 17+
- Maven 3.8+
- Google Chrome instalado
- Conexión a internet

---
# 1.- Módulo Login

## ✅ Happy Path

Se validan los siguientes flujos funcionales implementados en `sauceDemo.feature`:

1. **Login Exitoso**
    - Usuario: `standard_user`
    - Password: `secret_sauce`
    - Validación del título `"Swag Labs"`
    - Acceso correcto a la página de inventario

---

## ❌ Unhappy Path

Se valida el siguiente escenario negativo:

### 🔹 Login con Usuario Bloqueado
- Usuario: `locked_out_user`
- Password: `secret_sauce`
- Se valida el mensaje:

```bash
Epic sadface: Sorry, this user has been locked out.
```

Se verifica que el sistema impida el acceso al inventario.

---
# 2.- Módulo Compra (Carrito y Checkout)

## ✅ Happy Path

Se validan los siguientes flujos funcionales implementados en `sauceDemo.feature`:

1. **Agregar producto al carrito**
    - Producto: **Sauce Labs Backpack**
    - Click en botón `Add to cart`
    - Acceso al carrito (`/cart.html`)
    - Validación de que el producto aparece en el carrito

---

2. **Proceso completo de checkout**
    - Click en `Checkout`
    - Completar formulario:
      - Nombre 
      - Apellido
      - Código Postal
   - Click en `Continue`
   - Click en `Finish`
   - Validación del mensaje final:

```bash
Thank you for your order!
```

---

## ❌ Unhappy Path

Se valida el siguiente escenario negativo:

### 🔹 Intentar Iniciar Sesión con Usuario Bloqueado

- Se intenta autenticación inválida
- Se valida mensaje de error
- No se permite continuar con el flujo de compra

---

## ▶ Ejecución

### Ejecutar todos los tests

```bash
mvn clean verify
```

---

### Ejecutar regresión completa

```bash
mvn clean verify -Dcucumber.filter.tags="@regression"
```

---
### Ejecutar solo Happy Path

```bash
mvn clean verify -Dcucumber.filter.tags="@HappyPath"
```

---

### Ejecutar solo Unhappy Path

```bash
mvn clean verify -Dcucumber.filter.tags="@UnhappyPath"
```
---

### Ejecutar un escenario específico

```bash
mvn clean verify -Dcucumber.filter.tags="@SauseJ-2"
```

---
## 🛠 Tecnologías utilizadas

- Java 17
- Maven
- Serenity BDD
- Cucumber
- Selenium WebDriver
- JUnit 4
- ChromeDriver

---

# Estructura del Proyecto mi-proyecto-serenity-maven
```
└── 📁mi-proyecto-serenity-maven
    └── 📁src
        └── 📁test
            ├── 📁java
            │   ├── 📁page
            │   │   └── sauceJPage.java
            │   │
            │   ├── 📁steps
            │   │   └── sauceJSteps.java
            │   │
            │   ├── 📁stepdefinitions
            │   │   └── sauceJStepDefinitions.java
            │   │
            │   └── 📁runner
            │       └── SauceRunner.java
            │
            └── 📁resources
                └── 📁features
                    └── sauceDemo.feature
    ├── serenity.conf
    └── pom.xml
    
```

Jazmin Alejandra Chavez Rios