# TAYRA - Aplicación móvil de inventario

## 1. Descripción
TAYRA es una aplicación móvil Android desarrollada como proyecto formativo del programa de Análisis y Desarrollo de Software (ADSO) del SENA.

Su propósito es apoyar la gestión básica de productos mediante los módulos de inventario y recepción de mercancía.

## 2. Funcionalidades

### Inventario
- Registrar productos.
- Consultar productos registrados.
- Visualizar cantidades disponibles.

### Recepción de mercancía
- Buscar productos mediante su código.
- Registrar cantidades recibidas.
- Actualizar las existencias del inventario.

## 3. Tecnologías utilizadas
- Lenguaje: Java.
- Plataforma: Android.
- Entorno de desarrollo: Android Studio.
- Base de datos local: SQLite.
- Construcción: Gradle.
- Pruebas: JUnit 4 y pruebas instrumentadas de Android.

## 4. Arquitectura y organización

El proyecto utiliza una organización por paquetes:

- `com.tayra.app`: actividad principal.
- `com.tayra.app.model`: modelo Producto.
- `com.tayra.app.data`: acceso y persistencia de datos mediante ProductoRepository.
- `com.tayra.app.modules.inventory`: módulo de inventario.
- `com.tayra.app.modules.reception`: módulo de recepción.

## 5. Configuración Android
- SDK mínimo: 23.
- SDK de compilación: 36.
- SDK objetivo: 36.
- Versión de la aplicación: 1.0.

## 6. Pruebas
El proyecto incluye pruebas unitarias del modelo Producto y pruebas instrumentadas del repositorio SQLite.

## 7. Compilación
Abrir el proyecto desde Android Studio, sincronizar Gradle y ejecutar la configuración de compilación de la aplicación.

## 8. Autoría
Proyecto académico desarrollado para el programa Tecnólogo en Análisis y Desarrollo de Software (ADSO), SENA.

## 9. Repositorio
https://github.com/eder32138-sudo/TAYRA-Android
