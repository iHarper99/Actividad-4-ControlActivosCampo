#Control de Activos en Campo



El sistema **Control de Activos en Campo** es una aplicación desarrollada en Java que tiene como propósito principal mejorar la gestión, control y monitoreo de activos operativos dentro de entornos industriales. Este sistema permite registrar, actualizar, consultar y dar seguimiento a herramientas, equipos y maquinaria utilizados en campo, integrando funcionalidades que facilitan la toma de decisiones y reducen pérdidas operativas.

El problema identificado en este contexto radica en la falta de control estructurado sobre los activos, lo que provoca inconsistencias en la asignación, pérdida de equipos, falta de trazabilidad y escasa visibilidad del estado real de los recursos disponibles. Estas deficiencias impactan directamente en la eficiencia operativa y generan costos adicionales para las organizaciones.

Como solución, se desarrolló una aplicación de escritorio que centraliza la información de los activos, permitiendo su registro, modificación, eliminación y consulta en tiempo real. Adicionalmente, el sistema incorpora un historial de movimientos que proporciona trazabilidad, así como indicadores visuales, alertas operativas y mecanismos de exportación de datos para análisis externo. La persistencia automática mediante archivos CSV asegura la continuidad de la información incluso después de cerrar la aplicación.

En términos de arquitectura, el sistema está construido bajo un enfoque modular simple de aplicación de escritorio. Se compone de una capa de presentación implementada con Java Swing, una capa de modelo representada por las clases `Activo` y `Movimiento`, y un mecanismo de persistencia basado en archivos locales en formato CSV. Esta estructura permite un desarrollo ágil, fácil mantenimiento y escalabilidad futura hacia arquitecturas más robustas.

---

#Tabla de Contenidos

* [Requerimientos](#requerimientos)
* [Instalación](#instalación)
* [Configuración](#configuración)
* [Uso](#uso)
* [Contribución](#contribución)
* [Roadmap](#roadmap)

---

##Requerimientos

El sistema no requiere una infraestructura compleja para su ejecución, ya que fue diseñado como una aplicación de escritorio autónoma. No es necesario contar con servidores de aplicación, servidores web ni bases de datos externas, lo cual simplifica significativamente su implementación.

Para su correcto funcionamiento, se requiere contar con una instalación de Java Development Kit (JDK) en versión 8 o superior. No se utilizan paquetes adicionales ni dependencias externas, lo que permite ejecutar el sistema en cualquier entorno compatible con Java sin configuraciones adicionales.

Debido a su naturaleza local, el sistema puede ejecutarse en sistemas operativos como Windows, Linux o macOS, siempre que cuenten con soporte para la máquina virtual de Java.

---

##Instalación

Para trabajar con el sistema en un entorno de desarrollo, es necesario clonar el repositorio desde GitHub y abrir el proyecto en un entorno de desarrollo como NetBeans. Una vez cargado el proyecto, puede ejecutarse directamente desde el IDE sin necesidad de configuraciones adicionales.

En cuanto a la ejecución del sistema para usuarios finales, se proporciona un archivo ejecutable en formato `.jar`. Este archivo se encuentra dentro de la carpeta `dist` generada automáticamente al compilar el proyecto. Para ejecutar el sistema, basta con abrir una terminal en dicha carpeta y ejecutar el comando correspondiente para lanzar la aplicación.

Las pruebas manuales del sistema consisten en validar las funcionalidades principales, como el registro de activos, edición de información, eliminación de registros, uso de filtros, generación de datos de prueba, exportación de información y verificación de persistencia tras reiniciar la aplicación.

En relación con la implementación en producción, dado que se trata de una aplicación de escritorio, esta se considera desplegada al ejecutarse en un entorno local. No aplica su despliegue en plataformas como Heroku, ya que no es una aplicación web, aunque podría migrarse en futuras versiones hacia arquitecturas basadas en servicios.

---

##Configuración

El sistema no requiere configuraciones complejas por parte del usuario. De manera automática, se generan archivos de almacenamiento local que permiten conservar la información registrada durante el uso del sistema.

Entre estos archivos se encuentran aquellos destinados al almacenamiento del inventario de activos y del historial de movimientos, los cuales se guardan en formato CSV dentro del directorio del proyecto. Asimismo, el sistema permite generar archivos adicionales de exportación para análisis externo.

La configuración de los requerimientos se limita a asegurar que el entorno cuente con Java correctamente instalado y configurado en el sistema operativo, lo cual es suficiente para ejecutar la aplicación sin inconvenientes.

---

##Uso

El sistema está diseñado para ser utilizado de manera intuitiva por el usuario final. A través de la interfaz gráfica, es posible registrar nuevos activos proporcionando información relevante como código, nombre, categoría, ubicación y estado. Asimismo, el usuario puede consultar los activos existentes mediante herramientas de búsqueda y filtrado, editar su información o eliminarlos según sea necesario.

Una de las funcionalidades clave es la visualización de indicadores que permiten conocer en tiempo real el estado de los activos, así como un historial de movimientos que registra cada acción realizada dentro del sistema, facilitando la trazabilidad y auditoría de la información.

Desde una perspectiva administrativa, el sistema permite supervisar la operación general, identificar patrones en el uso de los activos, detectar posibles problemas mediante alertas y generar reportes exportables que apoyen la toma de decisiones.

---

##Contribución

Para contribuir al desarrollo del sistema, es necesario clonar el repositorio desde GitHub y trabajar sobre una copia local del proyecto. A partir de ahí, se recomienda crear una nueva rama de desarrollo para implementar mejoras o nuevas funcionalidades sin afectar la rama principal.

Una vez realizados los cambios, estos deben registrarse mediante un commit con un mensaje descriptivo. Posteriormente, se deben enviar al repositorio remoto mediante un push y generar un Pull Request para su revisión. Finalmente, tras la validación correspondiente, los cambios podrán integrarse a la rama principal del proyecto.

Este flujo de trabajo permite mantener un control adecuado de versiones y asegurar la calidad del código en cada actualización.

---

##Roadmap

Como parte de la evolución del sistema, se han identificado diversas oportunidades de mejora que podrían implementarse en futuras versiones. Entre ellas se encuentra la integración con una base de datos relacional que permita una gestión más robusta de la información, así como la incorporación de un sistema de autenticación y control de usuarios.

También se contempla el desarrollo de una versión web del sistema que permita el acceso remoto, la implementación de dashboards interactivos para análisis avanzado, la generación de reportes en formato PDF y la integración con tecnologías emergentes como IoT para el seguimiento automatizado de activos en tiempo real.

Estas mejoras permitirán escalar el sistema hacia una solución más completa y alineada con entornos industriales de mayor complejidad.

---
