# Sistema de Control de Inventario y Pedidos

Aplicación de consola desarrollada en Java (Maven) para la gestión integral de inventario de almacén, control de usuarios y procesamiento de pedidos, implementando estructuras de datos desde cero.

##  Estructuras de Datos Implementadas

• Árboles Binarios (ArbolProductos): Búsqueda, inserción, actualización y eliminación rápida de productos en el inventario.
• Colas (ColaPedidos): Gestión y despacho de pedidos siguiendo el orden de llegada (FIFO).
• Listas Enlazadas (ListaProductos, ListaCategorias, ListaUsuarios): Administración dinámica de categorías, registros y control de acceso (Login).
• Algoritmos de Ordenamiento y Recorrido: Organización y visualización estructurada de los registros del almacén.

## Arquitectura del Proyecto

El código está modularizado bajo el patrón de separación de responsabilidades:
• Main: Punto de entrada del sistema (TiendaNo).
• modelo: Definición de entidades y nodos (Nodo, Categoria).
• estructuras: Implementación lógica de árboles, colas y listas.
• acciones: Casos de uso del sistema (CRUD, entradas, menús, ordenamiento y autenticación).

## Tecnologías

• Lenguaje: Java
• Gestor de Proyectos: Apache Maven (pom.xml)
• IDE: Apache NetBeans

##  Mejoras Futuras (Roadmap)

• Persistencia en Base de Datos: Integración mediante JDBC con PostgreSQL o MySQL para almacenar de forma permanente el inventario, historial de pedidos y credenciales de usuarios.
• Ejecución Independiente: Empaquetado en un archivo ejecutable (.jar) para permitir el despliegue y uso del sistema directamente desde la terminal o escritorio, sin depender de un IDE.
• Interfaz Gráfica (GUI): Migración de la vista de consola hacia una interfaz visual más amigable (Java Swing / JavaFX o entorno web).
• Exportación de Reportes: Generación automática de reportes de stock y movimientos en formato .csv o .pdf.
