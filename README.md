# Cotizacion

Proyecto Cotización usando base de datos (Java Swing + MySQL, Maven, NetBeans).

## Cómo ejecutarlo
1. Ejecutar `cotizacion.sql` en MySQL (crea la base `sistemas`, la tabla `cotizacion` y el usuario `cotizacion`/`123456`).
2. Abrir el proyecto en NetBeans (Maven) y ejecutar `jdgMenu` (clase principal).

## Clases
- `Cotizacion`: atributos, constructores, get/set y cálculos (pago inicial, total a financiar, pago mensual).
- `dbMetodos`: interfaz con los métodos de base de datos.
- `CotizacionDb`: implementa `dbMetodos` con JDBC (insertar, actualizar, habilitar, deshabilitar, buscar, mostrarTabla).
- `jdlCotizacion`: ventana Swing (Nuevo, Buscar, Guardar, Habilitar, Deshabilitar, Limpiar, Cancelar, Cerrar, tabla con combo Activas / No Activas).

![Diagrama de clases](src/main/java/imagenes/diagrama_clases_lucidchart.png)
