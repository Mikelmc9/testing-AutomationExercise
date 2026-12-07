# Reporte de Defectos (Bug Reports)

---

### BUG-01: El campo de cantidad en el carrito permite ingresar valores negativos o cero mediante teclado
* **Severidad:** Media
* **Prioridad:** Media
* **Entorno:** Google Chrome v158 / Windows 11 / `https://automationexercise.com`
* **Precondiciones:** Estar en la página de detalle de cualquier producto.
* **Pasos para reproducir:**
  1. Navegar a `Products` y hacer clic en `View Product` del primer artículo (*Blue Top*).
  2. Seleccionar el campo numérico `Quantity`.
  3. Borrar el valor `1`, escribir `-5` (o `0`) y hacer clic en `Add to cart`.
  4. Hacer clic en `View Cart` en el modal de confirmación.
* **Resultado Actual:** El sistema acepta el número negativo y muestra en el carrito una cantidad de `-5` con un total de precio negativo (`Rs. -2500`).
* **Resultado Esperado:** El campo `Quantity` debe validar que el valor mínimo permitido sea `1`, bloqueando números negativos, cero o caracteres no numéricos.
* **Estado:** Abierto

---

### BUG-02: Búsqueda de productos no recorta espacios en blanco al inicio o final de la cadena (Trim)
* **Severidad:** Baja
* **Prioridad:** Baja
* **Entorno:** Google Chrome v158 / Windows 11 / `https://automationexercise.com`
* **Precondiciones:** Estar en la página `/products`.
* **Pasos para reproducir:**
  1. Hacer clic en el campo `Search Product`.
  2. Ingresar `"  Blue Top  "` (con espacios en blanco antes y después del texto).
  3. Hacer clic en el botón de búsqueda (lupa).
* **Resultado Actual:** La sección `SEARCHED PRODUCTS` aparece vacía sin arrojar coincidencias.
* **Resultado Esperado:** El buscador debe aplicar `.trim()` a la entrada del usuario y devolver el producto `Blue Top`.
* **Estado:** Abierto
