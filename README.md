# Gestor de Pedidos - Versión Legacy (El Antes) 🚀

Este repositorio forma parte de mi portafolio personal proyectos que realicé durante mis años de estudio en el curso DAM y representa la **Versión 1.0 (Legacy)** de un sistema de gestión de pedidos de escritorio. El propósito de este repositorio es documentar mi evolución técnica, dejando en evidencia las decisiones arquitectónicas del pasado para contrastarlas con un enfoque moderno, limpio y eficiente en mis proyectos actuales.

---

## 📄 Flujo de la Aplicación

El sistema emula el ecosistema interno de gestión de compras para una empresa mediante las siguientes interfaces y dinámicas:

1. **Pantalla de Autenticación (Login):** Control de acceso protegido para empleados/usuarios del sistema. *Nota: En esta versión legacy, el sistema requiere de una base de datos pre-poblada con credenciales fijas para su funcionamiento.*
2. **Listado de Pedidos (Panel Principal):** Una vez autenticado, el usuario visualiza exclusivamente sus pedidos en una tabla dinámica.
    * **Indicadores:** En la parte superior se expone el correo del usuario activo y en la inferior un contador con el **total de pedidos** registrados.
    * **Acciones:** Botones dedicados para `Añadir` nuevos pedidos, `Borrar` registros seleccionados y un botón de `Logout` para cerrar la sesión de forma segura.
3. **Detalle de Ítems (Doble Clic):** Al interactuar mediante un doble clic sobre cualquier pedido de la tabla, la aplicación redirige a la ventana de **Listado de Ítems**.
    * Esta sección desglosa los productos específicos asociados a la orden de compra.
    * Permite `Añadir Ítems` (catálogo de productos disponibles), `Actualizar`, `Borrar` elementos (recalculando el importe total automáticamente) e `Imprimir` (módulo nativo de JasperReports actualmente deshabilitado para entornos de demostración).

---

## 🛠️ Stack Tecnológico

* **Lenguaje:** Java 20 / 21
* **Framework UI:** JavaFX (Control de vistas mediante archivos FXML)
* **Persistencia (ORM):** Hibernate ORM Core 6.3.0.Final
* **Base de Datos:** MySQL 8.x
* **Gestor de Dependencias:** Maven
* **Librerías:** Lombok (Reducción de código boilerplate)

---

## 🧠 Autocrítica y Próximas Mejoras (Hacia la Versión Moderna)

Al analizar esta versión con mi perspectiva técnica actual, he identificado puntos críticos de mejora que están siendo abordados en la nueva versión del ecosistema:

* **Seguridad y Modularidad de Datos:** Sustituir la dependencia de una base de datos pre-poblada por un sistema dinámico de autoregistro. Implementar encriptación robusta (como `BCrypt`) para las contraseñas en lugar de texto plano.
* **Experiencia de Usuario e Identidad Visual (UX/UI):** La interfaz actual abusa de paletas cromáticas saturadas y elementos superpuestos. La nueva versión adoptará un diseño **estilo e-commerce minimalista, elegante y limpio**, priorizando la usabilidad.
* **Ciclo de Vida en ORM:** Corrección de la sincronización de cascadas (`CascadeType.ALL`) mediante la implementación del atributo `orphanRemoval = true` en las relaciones bidireccionales de Hibernate para evitar errores de persistencia al eliminar registros hijos.
* **Portabilidad:** Corrección de rutas absolutas del sistema operativo (`C:\Users\...`) que limitaban el despliegue multiplataforma, sustituyéndolas por la lectura dinámica de recursos en el `ClassLoader` de Java.
* **Calidad de Código:** Estandarización en el nombrado de ventanas, componentes de JavaFX y migración hacia una arquitectura en capas desvinculando la lógica de negocio de los controladores de la vista.

---

## 💻 Instalación y Despliegue rápido

### Requisitos:
* Java JDK 17 o superior.
* Servidor MySQL activo en el puerto `3306`.

### Configuración:
1. Importa el script de la base de datos ubicado en `/database/gestionpedidos.sql` en tu servidor local.
2. Asegúrate de verificar las credenciales de tu servidor de base de datos en `src/main/resources/hibernate.cfg.xml`.
3. Ejecuta el proyecto utilizando Maven:
   ```bash
   mvn clean javafx:run