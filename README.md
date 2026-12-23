# 📚 BiblioTech - Suite de Pruebas Automatizadas (Proyecto Final)

Proyecto final de la Unidad Didáctica **Testing y Automatización de Pruebas Funcionales** (I.E.S.T.P. "Manuel Núñez Butrón" - Juliaca).

## 🛠️ Tecnologías y Herramientas Utilizadas
* **Lenguaje y Framework Base:** Java 17 + Spring Boot (`localhost:8080`)
* **Pruebas Unitarias (Caja Blanca):** JUnit 5
* **Pruebas de API REST e Integración:** Postman (Colección v2.1 con scripts de aserción)
* **Automatización Web E2E:** Selenium WebDriver (Microsoft Edge)
* **Patrón de Diseño:** Page Object Model (`POM`)
* **Framework de Ejecución y Datos:** TestNG (`@DataProvider`, prioridades y reportes)

## 📂 Estructura del Proyecto
* `src/main/java/.../biblio/` → Aplicación Spring Boot, `LibroController` (API REST) y `PrestamoService`.
* `src/main/resources/static/` → Interfaces web de prueba (`formulario.html`, `interfaz.html`, `esperas.html`, `excepciones.html`).
* `src/test/java/.../biblio/pages/` → Clases **Page Object Model** (`FormularioPage`, `EsperasPage`, `ExcepcionesPage`) con XPath avanzado, Localizadores Relativos, Esperas Explícitas y manejo de excepciones.
* `src/test/java/.../biblio/tests/` → Suite principal `BiblioTechSuiteTest` con TestNG y `@DataProvider`.
* `postman/` → Colección exportada con pruebas HTTP y validaciones JSON.
* `capturas/` → Evidencias automáticas generadas por Selenium (`TakesScreenshot`).

## ▶️ Cómo Ejecutar las Pruebas
1. Ejecutar `BiblioApplication.java` para levantar el servidor local en `http://localhost:8080`.
2. Ejecutar `PrestamoServiceTest.java` (JUnit 5) para validar las pruebas unitarias.
3. Importar la colección ubicada en `postman/` y ejecutar el *Collection Runner*.
4. Ejecutar `BiblioTechSuiteTest.java` (TestNG) para correr la suite web automatizada completa.
