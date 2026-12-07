# Plan de Pruebas - Automation Exercise E-Commerce

## 1. Objetivo
Validar el correcto funcionamiento de los flujos críticos de negocio de la plataforma web **Automation Exercise** (registro de usuarios, autenticación, catálogo de productos, carrito de compras y formulario de contacto), asegurando la integridad de los datos y una experiencia de usuario libre de errores bloqueantes.

## 2. Alcance (Scope)
* **En alcance (In-Scope):**
  * Registro, inicio de sesión y eliminación de cuentas de usuario.
  * Búsqueda de productos por palabra clave y filtrado por categoría.
  * Gestión del carrito de compras (agregar productos, verificar cantidades y precios).
  * Envío del formulario de atención al cliente (*Contact Us*).
* **Fuera de alcance (Out-of-Scope):**
  * Procesamiento real de pasarelas de pago con tarjetas de crédito reales.
  * Pruebas de carga y estrés (Performance Testing).

## 3. Estrategia y Tipos de Prueba
* **Pruebas Funcionales (Caja Negra):** Validación de flujos positivos (*Happy Path*), negativos y valores límite.
* **Pruebas de Regresión Automatizadas:** Automatización de los casos críticos mediante Java, Selenium WebDriver y TestNG.
* **Pruebas de API:** Validación de endpoints REST mediante Postman.

## 4. Entorno de Pruebas
* **URL:** `https://automationexercise.com`
* **Navegadores:** Google Chrome (v158+), Mozilla Firefox.
* **Sistema Operativo:** Windows 11.

## 5. Criterios de Entrada y Salida
* **Entrada:** Entorno disponible y accesible; casos de prueba diseñados y revisados.
* **Salida:** 100% de los casos críticos (*Smoke Test*) ejecutados y aprobados; cero defectos de severidad Crítica o Alta abiertos.
