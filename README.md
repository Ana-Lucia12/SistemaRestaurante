# Sistema de Pedidos de Restaurante

## Descripción

Este proyecto se trata una aplicación de escritorio desarrollada en Java Swing para gestionar pedidos de un restaurante.

El sistema permite registrar pedidos, mostrarlos en una tabla, buscarlos por código, actualizar la información y eliminar registros. Todos los datos se almacenan en una base de datos MySQL.

## Funciones principales

- Registrar pedidos.
- Listar todos los pedidos guardados.
- Buscar pedidos por código.
- Actualizar pedidos existentes.
- Eliminar pedidos con confirmación.
- Validar los datos antes de guardarlos.
- Mostrar mensajes de error cuando la información no es válida.
- Conectarse a una base de datos mediante JDBC.

## Datos del pedido

Cada pedido contiene:

- Código.
- Nombre del cliente.
- Platillo.
- Cantidad.
- Estado.
- Total.

## Estructura del proyecto

El proyecto está organizado por capas:

### Modelo

Contiene la clase `Pedido`, que representa la información de cada pedido.

### Datos

Contiene la conexión con MySQL y la clase `PedidoDAO`, encargada de guardar, listar, buscar, actualizar y eliminar registros en la base de datos.

### Negocio

Contiene la clase `PedidoNegocio`, donde se realizan las validaciones y se controlan las operaciones antes de enviarlas al DAO.

### Excepciones

Contiene la excepción personalizada `DatoInvalidoException`, utilizada para mostrar mensajes cuando los datos ingresados no son correctos.

### Presentación

Contiene la clase `MainFrame`, que corresponde a la interfaz gráfica del sistema.

## Requisitos para ejecutar

- Java JDK.
- NetBeans.
- MySQL Server.
- MySQL Workbench.
- Conector JDBC de MySQL.
- Base de datos `restaurante`.

## Base de datos

Se debe crear la base de datos ejecutando el archivo:

`restaurante.sql`

La base de datos contiene la tabla `pedido`.

## Configuración de la conexión

En la clase `ConexionBD.java` se deben revisar estos datos:

java
static String url = "jdbc:mysql://localhost:3306/restaurante";
static String user = "root";
static String pass = "contraseña";

Se debe reemplazar "contraseña" por la contraseña de MySQL de la computadora donde se ejecutará el proyecto.

## Cómo ejecutar el proyecto
- Abrir el proyecto en NetBeans.
- Verificar que MySQL esté iniciado.
- Ejecutar el archivo restaurante.sql.
- Agregar el conector JDBC de MySQL al proyecto.
- Configurar el usuario y la contraseña en ConexionBD.java.
- Ejecutar la clase MainFrame.java.

## Integrantes
Yariela Matarrita Arias: modelo, base de datos y acceso a datos.
Ana Lucía Vargas Rodríguez: capa de negocio, excepciones e interfaz gráfica.


