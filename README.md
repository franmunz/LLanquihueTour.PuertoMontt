# Evaluación Final Transversal – Desarrollo Orientado a Objetos I

## Autor del proyecto

- Nombre: Francisca Muñoz
- Carrera: Analista Programador Computacional

## Descripción del sistema

Este proyecto corresponde a la Evaluación Final Transversal de la asignatura Desarrollo Orientado a Objetos I. Se trata de un sistema orientado a objetos desarrollado en Java, cuyo objetivo es modelar y gestionar entidades representativas de un dominio real, aplicando los principios de encapsulamiento, composición, herencia, polimorfismo e interfaces.

# Llanquihue Tour

El programa permite gestionar la información de la agencia Llanquihue Tour mediante un sistema modular desarrollado en Java. Sus principales funcionalidades son:

1. Registrar y administrar diferentes tipos de personas:
- Clientes.
- Guías turísticos.
- Operadores de transporte.
- Proveedores de alojamiento.

2. Gestionar productos turísticos, como tours o excursiones, almacenando su nombre, descripción y precio.
3. Crear órdenes de compra, relacionando un cliente con el producto adquirido y el método de pago utilizado.
4. Leer la información desde un archivo .txt, convirtiendo automáticamente cada registro en un objeto del sistema.
5. Almacenar la información utilizando colecciones (ArrayList y HashMap) para facilitar la organización y el acceso a los datos.
6. Buscar clientes por su RUT.
7. Filtrar información, por ejemplo, productos según su precio.
8. Mostrar en pantalla la información de los registros y las órdenes de compra.
9. Validar el formato del RUT mediante una excepción personalizada (RutInvalidoException), evitando el ingreso de datos incorrectos.

### El programa demuestra la aplicación de los principales conceptos de Programación Orientada a Objetos:

- **Encapsulamiento:** los atributos son privados y se accede a ellos mediante métodos públicos.
- **Herencia:** la clase abstracta Persona es la base para Cliente, GuiaTuristico, OperadorTransporte y ProveedorAlojamiento.
- **Polimorfismo:** mediante la interfaz Registrable y una lista polimórfica (ArrayList<Registrable>).
- **Composición:** clases como Persona contienen un Rut y una Direccion, mientras que OrdenDeCompra está compuesta por un Cliente, un Producto y una Tarjeta.
- **Manejo de excepciones:** se utiliza una excepción personalizada para validar el RUT.

## Estructura del proyecto

LlanquihueTourApp
│
├── src
│ └── main
│  └── java
│   └── llanquihue.tour
│   │
│   ├── data
│   │ └── GestorDatos.java
│   │ └── LectorArchivos.java
│   │
│   ├── interfaces
│   │ └── Registrable
│   │
│   ├── app
│   │ └── Main.java
│   │
│   └── model
│   │ ├── Cliente.java
│   │ ├── Direccion.java
│   │ ├── GuiaTuristico.java
│   │ ├── OperadorTransporte.java
│   │ ├── OrdenDeCompra.java
│   │ ├── Persona.java
│   │ ├── Producto.java
│   │ ├── ProveedorAlojamiento.java
│   │ ├── Rut.java
│   │ ├── Tarjeta.java
│   │
│   └── util
│     └── RutInvalidoException.java
│  
├── datos.txt
│
├── pom.xml
└── README.md


## Funcionalidades de las clases

- ### Persona (clase abstracta)

Es la clase base del sistema. Contiene los atributos y comportamientos comunes de todas las personas registradas en la agencia.

Responsabilidades:

- Almacenar el nombre, RUT y dirección.
- Servir como clase padre de las demás categorías de personas.
- Implementar la interfaz Registrable.

- ### Rut

Representa el RUT de una persona.

Responsabilidades:

- Almacenar el número de RUT.
- Validar su formato al momento de crear el objeto.
- Lanzar una excepción si el formato no es válido.
- Ser utilizada mediante composición por la clase Persona.

- ### RutInvalidoException

Es una excepción personalizada.

Responsabilidades:

- Informar cuando un RUT no cumple con el formato esperado.
- Mejorar el control de errores durante la creación de personas.

- ### Direccion

Representa la dirección asociada a una persona.

Responsabilidades:

- Guardar la calle y la ciudad.
- Ser utilizada mediante composición por la clase Persona.

- ### Cliente

Representa a los clientes de la agencia que contratan los servicios turísticos.

Responsabilidades:

- Almacenar el correo electrónico y teléfono del cliente.
- Heredar los datos generales desde Persona.
- Mostrar la información del cliente.

- ### GuiaTuristico

Representa a los guías turísticos que realizan las excursiones.

Responsabilidades:

- Almacenar la especialidad del guía (por ejemplo, trekking o turismo cultural).
- Heredar la información general desde Persona.

- ### OperadorTransporte

Representa a los operadores encargados del transporte de los turistas.

Responsabilidades:

- Guardar el tipo de transporte ofrecido.
- Heredar los datos básicos de Persona.

- ### ProveedorAlojamiento

Representa a los proveedores de hospedaje que trabajan con la agencia.

Responsabilidades:

- Almacenar el nombre o tipo de alojamiento ofrecido.
- Heredar los datos generales desde Persona.

- ### Producto

Representa un servicio turístico ofrecido por la agencia.

Responsabilidades:

- Almacenar el nombre del producto.
- Guardar la descripción o tipo de tour.
- Registrar el precio del servicio turístico.

- ### Tarjeta

Representa el medio de pago utilizado por un cliente.

Responsabilidades:

- Almacenar el número de tarjeta.
- Guardar el banco.
- Registrar el tipo de tarjeta (crédito o débito).

- ### OrdenDeCompra

Representa la compra realizada por un cliente. Funciona mediante la composición de las clases Cliente, Producto y Tarjeta.

Responsabilidades:

- Relacionar un cliente con el producto adquirido.
- Asociar el medio de pago utilizado.
- Mostrar toda la información de la compra.

- ### Registrable (Interfaz) 

Define los comportamientos comunes de las entidades registrables del sistema.

Responsabilidades:

- Declarar los métodos registrar() y mostrarDatos().
- Permitir el uso de polimorfismo mediante listas de tipo Registrable.

- ### GestorDatos

Es la clase encargada de administrar toda la información del sistema.

Responsabilidades:

- Almacenar clientes, productos y órdenes de compra.
- Mantener la lista polimórfica de entidades registrables.
- Agregar nuevos objetos.
- Buscar clientes.
- Filtrar información.
- Mostrar registros y órdenes de compra.

- ### LectorArchivos

Es la clase encargada de leer los archivos de texto.

Responsabilidades:

- Leer el archivo .txt.
- Separar la información por tipo de registro.
- Crear los objetos correspondientes.
- Enviar los objetos al GestorDatos.

- ### Main

Es el punto de inicio de la aplicación.

Responsabilidades:

- Crear el gestor de datos.
- Cargar la información desde el archivo de texto.
- Ejecutar las funciones principales del programa.
- Mostrar registros, órdenes de compra, búsquedas y filtros.


## Instrucciones para clonar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

git clone https://github.com/franmunz/LLanquihueTour.PuertoMontt

2. Abre el proyecto en IntelliJ IDEA.
3. Verifica que los archivos .txt estén correctamente ubicados.
4. Ejecuta el archivo Main.java desde el paquete app.
