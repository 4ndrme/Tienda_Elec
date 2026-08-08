# 🛒 Tienda_Elec - Sistema de Gestión de Inventario

Una aplicación de consola ligera desarrollada en Java para administrar el inventario de una tienda. El sistema permite gestionar categorías y productos mediante una interfaz interactiva en la terminal, aplicando principios básicos de Programación Orientada a Objetos (POO).

## 🚀 Funcionalidades Principales

El sistema opera a través de un menú en bucle que ofrece las siguientes operaciones:

*   **Gestión de Categorías:** 
    *   Crear nuevas categorías.
    *   Eliminar categorías existentes.
*   **Gestión de Productos:** 
    *   Agregar productos (asignándoles nombre, stock y precio) directamente a una categoría específica.
    *   Eliminar productos del inventario.
*   **Visualización de Inventario:** 
    *   Muestra el catálogo completo organizado, detallando el stock disponible y el precio unitario de cada artículo.
*   **Búsqueda Inteligente (Flexible):**
    *   **Buscar Productos:** Permite encontrar un producto en todo el inventario ingresando solo una parte de su nombre. Es insensible a mayúsculas y minúsculas.
    *   **Explorar por Categoría:** Permite buscar una categoría (usando coincidencias parciales de texto) y lista automáticamente todos los productos registrados dentro de ella.

## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** Java
*   **Paradigma:** Programación Orientada a Objetos (Clases, Encapsulamiento).
*   **Estructuras de Datos:** `ArrayList` (Listas dinámicas para almacenar el inventario en memoria durante la ejecución).

## 💻 Instalación y Uso

1. Clona este repositorio en tu máquina local.
2. Abre el proyecto en tu entorno de desarrollo integrado (IDE) preferido, como IntelliJ IDEA, Eclipse o VS Code.
3. Ubica el archivo `Main.java` dentro de la carpeta fuente (`src`).
4. Compila y ejecuta el proyecto.
5. Interactúa con el menú directamente desde la consola ingresando el número de la opción deseada.
