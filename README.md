# Exportación de Reportes Financieros con Polimorfismo en Java

## Descripción

Este proyecto implementa un sistema de exportación de reportes financieros utilizando **interfaces, polimorfismo y manejo de excepciones** en Java.

El programa recibe un reporte financiero en formato de texto y permite exportarlo a tres formatos diferentes:

- **PDF:** representa un documento con título, tabla de conceptos, montos y resultado neto.
- **Excel:** representa una hoja de cálculo con datos numéricos y una fórmula para calcular el resultado neto.
- **HTML:** genera la estructura de una página web con una tabla y colores para diferenciar ingresos y egresos.

El sistema utiliza una interfaz común para que todos los exportadores puedan trabajar con el mismo contenido, aplicando una transformación específica para cada formato.

## Funcionamiento del programa

El funcionamiento se divide en las siguientes etapas:

1. Se recibe el contenido del reporte como una cadena de texto.
2. La clase `Reporte` interpreta el contenido y separa el título de las filas de datos.
3. Cada fila contiene un concepto y un monto separados por punto y coma (`;`).
4. Se registran los exportadores disponibles en el motor de reportes.
5. El motor recorre los exportadores y ejecuta su método `exportar()`.
6. Cada exportador presenta el reporte con la estructura correspondiente a su formato.
7. Si ocurre un error de validación, el motor lo captura y continúa con los demás exportadores.

## Clases principales

| Clase | Responsabilidad |
|---|---|
| `Exportable` | Define el contrato común para los exportadores mediante métodos de formato, extensión y exportación. |
| `Reporte` | Interpreta el contenido, almacena el título y las filas, calcula el resultado neto y formatea los montos. |
| `ExportadorPDF` | Representa la exportación del reporte al formato PDF. |
| `ExportadorExcel` | Representa la exportación a una hoja de cálculo Excel. |
| `ExportadorHTML` | Representa la generación de un documento HTML. |
| `MotorReportes` | Registra los exportadores, ejecuta las exportaciones y controla los errores. |
| `Main` | Contiene el método principal y los datos utilizados para probar el sistema. |

## Datos utilizados

El programa procesa el siguiente balance trimestral:

| Concepto | Monto |
|---|---:|
| Ventas | $1.500.000,00 |
| Servicios | $420.000,00 |
| Costo de mercadería | -$800.000,00 |
| Sueldos | -$450.000,00 |
| Alquileres | -$120.000,00 |
| Impuestos | -$95.000,00 |
| **Resultado neto** | **$455.000,00** |

El resultado neto se obtiene sumando los ingresos positivos y los egresos negativos.

## Resultados esperados

### Primera prueba: exportación del balance

El motor registra tres exportadores y procesa el mismo reporte en cada uno.

- PDF: exportación exitosa.
- Excel: exportación exitosa.
- HTML: exportación exitosa.

**Resultado:** 3 exportaciones exitosas de 3 formatos.

### Segunda prueba: reporte inválido

Se intenta exportar un reporte que contiene únicamente un título y no posee filas de datos.

La clase `Reporte` detecta que no existen filas y lanza una excepción `IllegalArgumentException`.

El motor captura el error individualmente en cada exportador, sin interrumpir el procesamiento.

**Resultado:** 0 exportaciones exitosas de 3 formatos.

## Conceptos de programación aplicados

- **Interfaces:** utilización de `Exportable` para establecer un contrato común.
- **Polimorfismo:** ejecución del método `exportar()` mediante diferentes implementaciones.
- **Abstracción:** separación de las operaciones de exportación de sus detalles específicos.
- **Encapsulamiento:** atributos privados en la clase `Reporte`.
- **Clases internas:** implementación de `Fila` dentro de `Reporte`.
- **Colecciones:** utilización de `ArrayList` y `List` para almacenar filas y exportadores.
- **Manejo de excepciones:** utilización de `try-catch` para controlar errores de procesamiento.
- **Validación de datos:** comprobación del contenido, estructura de las filas y formato de los montos.
- **Separación de responsabilidades:** interpretación del reporte y exportación en clases diferentes.

## Tecnologías utilizadas

- Lenguaje: Java.
- Versión mínima: Java 11.
- Entorno de desarrollo: IntelliJ IDEA.
- Colecciones: `ArrayList` y `List`.
- Clases auxiliares: `String`, `Locale` e `IllegalArgumentException`.

## Ejecución del proyecto

<img width="700" height="785" alt="image" src="https://github.com/user-attachments/assets/69cbc96e-8594-4689-bf68-1f2866968eb0" />
<img width="995" height="787" alt="image" src="https://github.com/user-attachments/assets/47f9981d-c5de-4b2f-807b-2d2f3e82c131" />

## Estructura del proyecto

```text
ExportacionReportesFinancieros/
├── src/
│   └── ExportacionReportesFinancieros/
│       ├── Exportable.java
│       ├── Reporte.java
│       ├── ExportadorPDF.java
│       ├── ExportadorExcel.java
│       ├── ExportadorHTML.java
│       ├── MotorReportes.java
│       └── Main.java
└── README.md
```

## Objetivo del ejercicio

Practicar el uso de interfaces y polimorfismo mediante un sistema que permite procesar un mismo reporte financiero utilizando diferentes formatos de exportación.

El ejercicio también permite trabajar con colecciones, clases internas, validación de datos, manejo de excepciones y separación de responsabilidades.
