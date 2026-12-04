# Proyecto Cotización

## Descripción
Sistema de escritorio desarrollado en Java con NetBeans y MySQL para administrar cotizaciones. Permite registrar, consultar, modificar, habilitar y deshabilitar cotizaciones.

## Tecnologías utilizadas
- Java 17
- NetBeans
- Maven
- MySQL
- JDBC
- JCalendar / JDateChooser
- Java Swing

## Estructura del proyecto

Dentro del paquete `com.mycompany.cotizacion` se encuentran las siguientes clases:

| Archivo | Descripción |
|---|---|
| `Cotizacion.java` | Contiene los atributos, constructores, getters, setters y cálculos de la cotización. |
| `CotizacionDb.java` | Administra la conexión y las operaciones con la base de datos. |
| `dbMetodos.java` | Interfaz que define los métodos de acceso a datos. |
| `jdlCotizacion.java` | Ventana principal para administrar las cotizaciones. |
| `jdgMenu.java` | Menú principal del sistema. |
| `TestDb.java` | Clase para realizar pruebas de conexión. |

## Base de datos

Nombre de la base de datos: `cotizaciones`

Tabla principal: `Cotizacion`

La tabla almacena información como:
- ID de cotización.
- Número de cotización.
- Descripción.
- Precio.
- Porcentaje de pago inicial.
- Plazo.
- Fecha.
- Estado.

El archivo `cotizacion.sql` contiene el script para crear la base de datos y su tabla.

## Funcionalidades

- Registrar nuevas cotizaciones.
- Buscar cotizaciones.
- Modificar información.
- Calcular el pago inicial.
- Calcular el total financiado.
- Calcular el pago mensual.
- Limpiar los campos.
- Habilitar y deshabilitar cotizaciones.
- Mostrar cotizaciones en una tabla.
- Filtrar cotizaciones por estado.
- Confirmar el cierre de la ventana.
- Actualizar la tabla después de las operaciones.

## Diagramas UML

El proyecto incluye los diagramas UML correspondientes a las clases principales y sus relaciones.

Archivos incluidos:
- `UML.puml`
- `UML.png`
- `UML PROYECTO COTIZACION.png`

## Instalación y ejecución

1. Descargar o clonar el repositorio.
2. Abrir el proyecto en NetBeans.
3. Tener instalado MySQL.
4. Ejecutar el archivo `cotizacion.sql` para crear la base de datos.
5. Verificar la configuración de conexión en `CotizacionDb.java`.
6. Esperar a que Maven descargue las dependencias.
7. Ejecutar el proyecto desde NetBeans.

## Repositorio

GitHub: https://github.com/kevinquirozpo-creator/unidad03

## Autor
Proyecto académico de Programación Orientada a Objetos.
