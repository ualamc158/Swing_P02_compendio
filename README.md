# Práctica Swing\_P02\_compendio: Gestión Apartamentos Turísticos 'IndalDomus'

## Descripción del proyecto

Este proyecto consiste en una aplicación de escritorio desarrollada en **Java** utilizando la biblioteca **Swing**. La aplicación, denominada "IndalDomus by Alberto", está diseñada para la gestión de apartamentos turísticos.

La funcionalidad principal implementada permite gestionar el **Alta de Pisos** a través de un formulario completo que valida y recoge datos tanto del arrendador como del inmueble, mostrando un resumen final. También incluye una estructura de menús y barras de herramientas con accesos directos y nemotécnicos para facilitar la navegación.

## Contenido de la publicación

El repositorio está organizado en los siguientes directorios:

* **`/desarrollo`**: Contiene el código fuente completo y el directorio del proyecto (Eclipse) para su importación y modificación.
* **`/ejecutable`**: Incluye el archivo `.jar` (Java Archive) listo para ejecutar la aplicación sin necesidad de un IDE.
* **`/documentación técnica`**: Contiene el Javadoc generado a partir del código fuente, detallando clases, métodos y jerarquías.
* **`/documentos`**: Incluye la documentación relativa al análisis de usabilidad de la interfaz gráfica.

## Desarrollo del proyecto

La aplicación sigue una arquitectura modular organizada en paquetes:

* `compendio2`: Contiene la lógica principal de las ventanas (`Main`, `VentanaPrincipal`, `VentanaAlta`).
* `paneles`: Contiene los paneles reutilizables (`PanelDatosArrendador`, `PanelDatosInmueble`, `PanelCabecera`, etc.) para mantener el código organizado y escalable.

Se han utilizado `GridBagLayout` y `FlowLayout` para el diseño de interfaces responsivas, así como validaciones de entrada en los formularios de alta.

## Despliegue (Cómo ejecutar la aplicación)

Instrucciones para ejecutar la aplicación desde el directorio `/ejecutable`.

### Windows

1. Asegúrate de tener instalado Java (JRE o JDK).
2. Navega a la carpeta `/ejecutable`.
3. Haz doble clic en el archivo `.jar` (por ejemplo, `IndalDomus.jar`).

### Línea de comandos

Si prefieres usar la terminal o si el doble clic no funciona:

1. Abre la terminal (CMD, PowerShell o Bash).
2. Navega hasta el directorio donde descargaste el ejecutable:

    `bash cd ruta/al/directorio/ejecutable `

3. Ejecuta el siguiente comando:

    `bash java -jar IndalDomus.jar `

## Construido con

* [Java](https://www.java.com/) - Lenguaje de programación.
* [Java Swing](https://docs.oracle.com/javase/tutorial/uiswing/) - Biblioteca gráfica para la interfaz de usuario.
* [Eclipse IDE](https://www.eclipse.org/) - Entorno de desarrollo integrado.

## Versionado

* **Versión 1.0** - Versión inicial entregada para la práctica Swing\_P02.

## Autores

* **Alberto Martínez Cánovas** - *Desarrollo y documentación*

## Licencia

Este proyecto tiene una **Licencia para uso educativo de Java Swing**. Está desarrollado con fines académicos y docentes.

## Recursos adicionales

* [Repositorio en GitHub](https://github.com/ualamc158)
