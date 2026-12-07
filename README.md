# Testing Automation Exercise

Proyecto de pruebas funcionales para [Automation Exercise](https://automationexercise.com), un sitio de práctica de comercio electrónico. Incluye casos manuales, una colección Postman para la API, scripts SQL para validar datos de un modelo e-commerce y pruebas automatizadas de interfaz con Java, Selenium WebDriver y TestNG.

## Estructura

| Ruta | Contenido |
| --- | --- |
| `docs-manual/` | Plan, matriz de casos y reportes de defectos. |
| `docs-API/` | Colección Postman y entorno de variables. |
| `database-testing-sql/` | Esquema y datos de prueba, consultas de validación y base SQLite. |
| `src/test/java/` | Pruebas TestNG y objetos de página Selenium. |
| `testng.xml` | Descriptor de suite TestNG; sus nombres de clase no coinciden con el paquete de las clases fuente (`tests`). |

## Casos de prueba

### Pruebas manuales

Los siguientes casos están identificados como manuales en la matriz [docs-manual/02-test-cases.md](docs-manual/02-test-cases.md).

| ID | Caso | Pasos principales | Resultado esperado |
| --- | --- | --- | --- |
| TC-06 | Registro con correo ya existente | Abrir Signup / Login, ingresar un correo registrado y enviar el formulario. | Se impide continuar y se muestra `Email Address already exist!`. |
| TC-07 | Eliminar un producto del carrito | Con un producto en el carrito, hacer clic en el icono para eliminarlo. | El producto desaparece y el carrito queda vacío. |
| TC-08 | Suscripción con email inválido | Ingresar un email sin `@` en el formulario de suscripción y enviarlo. | La validación HTML5 impide el envío por formato inválido. |

### Pruebas de API con Postman

Colección: [docs-API/Automation Exercise API.postman_collection.json](docs-API/Automation%20Exercise%20API.postman_collection.json). La colección contiene requests, pero no scripts de aserción automatizados.

| ID | Request | Validación esperada |
| --- | --- | --- |
| API-01 | `GET /productsList` | La respuesta contiene la lista de productos. |
| API-02 | `POST /searchProduct` (`search_product=top`) | La respuesta contiene productos coincidentes con la búsqueda. |
| API-03 | `POST /verifyLogin` con credenciales inválidas | La API rechaza las credenciales e informa que el usuario no fue encontrado. |
| API-04 | `POST /verifyLogin` sin el email requerido | La API devuelve una respuesta de solicitud inválida por falta del parámetro obligatorio. |

### Pruebas de base de datos (SQL)

Los scripts están en `database-testing-sql/`; las validaciones están en `qa-validation-queries.sql`.

| ID | Caso | Validación esperada |
| --- | --- | --- |
| TC-SQL-01 | Consultar usuario y revisar que la contraseña no esté en texto plano | Se encuentra el usuario de prueba y su valor almacenado no contiene la contraseña en texto plano. |
| TC-SQL-02 | Detectar emails duplicados | La consulta no devuelve filas. |
| TC-SQL-03 | Comparar el total de cada orden con la suma de sus ítems | La consulta no devuelve órdenes con diferencias. |
| TC-SQL-04 | Identificar productos sin stock | Se listan los productos con stock igual a cero. |
| TC-SQL-05 | Consultar compras e historial por usuario | Se muestran las órdenes, productos, cantidades y estados del usuario consultado. |

### Pruebas automatizadas de interfaz

Las clases se encuentran en `src/test/java/tests/` y utilizan objetos de página de `src/test/java/pages/`.

| ID | Caso | Cobertura |
| --- | --- | --- |
| TC-01 | Registro y eliminación de cuenta | Crea una cuenta con email único y comprueba los mensajes de creación y eliminación. |
| TC-02 | Inicio de sesión inválido | Verifica que se muestre el mensaje de credenciales incorrectas. |
| TC-03 | Búsqueda de producto por nombre | Busca `Blue Top` y valida el encabezado y el producto encontrado. |
| TC-04 | Agregar producto al carrito y verificar detalle | Agrega `Blue Top` y comprueba que aparezca en el carrito. |
| TC-05 | Envío del formulario de contacto | Envía el formulario y valida el mensaje de confirmación. |
| SMOKE-01 | Carga de página de inicio | Comprueba que el título sea `Automation Exercise`. Está en `SmokeTest` y no forma parte de las clases listadas en la suite `testng.xml`. |

## Requerimientos

- Java Development Kit (JDK) 21.
- Apache Maven instalado y disponible como `mvn` en la terminal.
- Google Chrome instalado. Selenium 4.27 utiliza Selenium Manager para resolver el controlador; puede requerirse acceso a Internet en la primera ejecución.
- Postman para ejecutar la colección de API.
- SQLite o una herramienta compatible para ejecutar los scripts SQL.
- Acceso a Internet para el sitio y las pruebas de API en `https://automationexercise.com`.

## Ejecución de las pruebas

### 1. Automatización con Maven

Desde la raíz del proyecto:

```bash
mvn test
```

Maven compila y ejecuta las clases de prueba. Los reportes se generan en `target/surefire-reports/` (si la ejecución usa Maven Surefire); los archivos existentes en `test-output/` son reportes guardados previamente.

Para ejecutar únicamente una clase:

```bash
mvn -Dtest=LoginTest test
```

Reemplaza `LoginTest` por `ProductsTest`, `ContactUsTest`, `RegisterTest` o `SmokeTest`.

### 2. Pruebas de API con Postman

1. Importa la colección `docs-API/Automation Exercise API.postman_collection.json`.
2. Importa el entorno `docs-API/AutomationExercise_Env.postman_environment.json` y selecciónalo.
3. En el entorno, establece la variable `base_url` en `https://automationexercise.com/api`.
4. Ejecuta los requests individualmente o toda la colección y revisa el contenido de cada respuesta frente a la tabla de casos de API.

### 3. Pruebas SQL con SQLite

Los scripts de esquema y carga inicial se ejecutan una sola vez en una base vacía. Para crear una nueva base de pruebas desde la raíz:

```bash
sqlite3 automation_exercise_pruebas.db
```

En la consola de SQLite:

```sql
.read database-testing-sql/schema-and-seed.sql
.read database-testing-sql/qa-validation-queries.sql
```

El comando crea `automation_exercise_pruebas.db` en la raíz y evita modificar la base incluida. Ejecuta `schema-and-seed.sql` solo una vez en esa base nueva; las consultas de validación requieren que el esquema y los datos de prueba ya estén cargados.

### 4. Pruebas manuales

1. Abre `https://automationexercise.com` en un navegador.
2. Consulta las precondiciones y los pasos detallados en `docs-manual/02-test-cases.md`.
3. Ejecuta los casos manuales de la tabla y registra el resultado observado.
4. Consulta `docs-manual/01-test-plan.md` para el alcance y `docs-manual/03-bug-reports.md` para los defectos reportados.
