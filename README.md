# Repaso de JUnit5 Contenido del proyecto
# 🧪 Documentación Técnica: Pruebas Unitarias `CuentaTest`

Este documento detalla la estructura, lógica y cobertura de las pruebas unitarias realizadas para el modelo de **Cuentas Bancarias**, utilizando **JUnit 5**. La suite de pruebas destaca por un uso avanzado de anotaciones, pruebas parametrizadas y control de ciclos de vida.

---

## 🏗️ 1. Preparación del Entorno (Ciclo de Vida)

Para garantizar que cada prueba sea independiente y tenga datos frescos, se utilizan las anotaciones de ciclo de vida de JUnit 5:

| Anotación | Propósito en el Código |
| :--- | :--- |
| `@BeforeAll` | Inicialización estática global. Registra el inicio de la suite. |
| `@BeforeEach` | Configura dos cuentas base: **Juank** ($100.123) y **Andres** ($200.123). |
| `@AfterEach` | Limpieza después de cada método de prueba. |
| `@AfterAll` | Cierre final de la ejecución de tests. |

---

## 📂 2. Organización de Pruebas (`@Nested`)

El código utiliza una estructura jerárquica para mejorar la legibilidad y el reporte:

### 🔹 Estado de la Cuenta (`CuentaStatusTest`)
Valida la integridad de los datos básicos de la entidad `Cuenta`:
* **Nombre:** Verifica que el titular sea el esperado.
* **Saldo:** Asegura que el saldo sea positivo y coincida con el valor inicial.
* **Referencia:** Valida la correcta implementación de `equals()`.

### 💸 Transacciones (`CuentaTransaccionesTest`)
Cubre la lógica de negocio crítica:
* **Débito/Crédito:** Aumenta o disminuye el saldo correctamente.
* **Excepciones:** Valida que se lance `DineroInsuficienteException` si el saldo es insuficiente.
* **Transferencias:** Prueba la comunicación entre dos cuentas a través del objeto `Banco`.

### 🏦 Relaciones del Sistema (`testRelacionBancoCuentas`)
Utiliza `assertAll` para validar múltiples condiciones en un solo bloque (Relación Banco-Cuenta), asegurando que si una falla, las demás sigan siendo evaluadas.

---

## ⚙️ 3. Ejecución Condicional y Entorno

Se han implementado pruebas inteligentes que se adaptan al entorno de ejecución:

- **OS:** Pruebas específicas para `Windows`, `Linux` o `Mac` (`@EnabledOnOs`).
- **JRE:** Validaciones según la versión de Java (8 o 17) (`@EnabledOnJre`).
- **Propiedades:** Uso de `@EnabledIfSystemProperty` y `@EnabledIfEnvironmentVariable` para entornos de desarrollo específicos.

---

## 📊 4. Pruebas Avanzadas

### 🔄 Pruebas Parametrizadas (`ParameterizedCuentaTest`)
Se ejecutan múltiples casos de prueba con diferentes fuentes de datos para la operación de débito:
1. **`@ValueSource`:** Valores simples (Strings/Doubles).
2. **`@CsvSource`:** Pares de datos (Índice y Monto).
3. **`@CsvFileSource`:** Carga masiva de datos desde un archivo `/data.csv`.
4. **`@MethodSource`:** Datos dinámicos generados por el método `montoList()`.

### ⏱️ Control de Tiempo y Repeticiones
* **`@RepeatedTest(5)`:** Ejecución aleatoria controlada 5 veces para verificar estabilidad.
* **`@Timeout`:** Asegura que procesos pesados (o simulaciones) no excedan los 5 segundos.
* **`assertTimeout`:** Verificación interna de tiempo de ejecución para bloques de código específicos.

---

## 🛠️ Tecnologías y Librerías
- **Lenguaje:** Java
- **Framework:** JUnit 5.10.x (Jupiter)
- **Matemáticas:** `BigDecimal` para precisión financiera.

---
> **Nota:** Este archivo fue generado automáticamente para documentar la calidad y robustez del código de pruebas de la clase `CuentaTest`.
