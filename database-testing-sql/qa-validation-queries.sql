-- ============================================================================
-- CONSULTAS DE VALIDACIÓN DE QA (Data Integrity & Business Rules)
-- ============================================================================

-- TC-SQL-01: Verificar registro de usuario y que la contraseña no esté en texto plano
SELECT user_id, name, email, password_hash
FROM users
WHERE email = 'juan.perez@test.com'
  AND password_hash NOT LIKE '%Pass123%';

-- TC-SQL-02: Verificar ausencia de correos electrónicos duplicados (Integridad)
SELECT email, COUNT(*) AS cantidad
FROM users
GROUP BY email
HAVING COUNT(*) > 1;
-- Resultado esperado: 0 filas devueltas.

-- TC-SQL-03: Validar cálculo financiero (El total de la orden debe coincidir con la suma de sus ítems)
SELECT 
    o.order_id,
    o.total_amount AS total_registrado_orden,
    SUM(oi.quantity * oi.unit_price) AS total_calculado_items,
    (o.total_amount - SUM(oi.quantity * oi.unit_price)) AS diferencia
FROM orders o
JOIN order_items oi ON o.order_id = oi.order_id
GROUP BY o.order_id, o.total_amount
HAVING o.total_amount <> SUM(oi.quantity * oi.unit_price);
-- Resultado esperado: 0 filas devueltas (ninguna orden con diferencias de cobro).

-- TC-SQL-04: Detectar productos sin stock (Out of Stock) para validar bloqueo en Frontend
SELECT product_id, name, category, stock
FROM products
WHERE stock = 0;

-- TC-SQL-05: Reporte cruzado de compras por usuario (Validación End-to-End de historial de órdenes)
SELECT 
    u.name AS cliente,
    u.email,
    o.order_id,
    p.name AS producto,
    oi.quantity AS cantidad,
    oi.unit_price AS precio_unitario,
    o.status AS estado_orden
FROM users u
INNER JOIN orders o ON u.user_id = o.user_id
INNER JOIN order_items oi ON o.order_id = oi.order_id
INNER JOIN products p ON oi.product_id = p.product_id
WHERE u.email = 'juan.perez@test.com';

