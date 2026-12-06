# Tarea 4.1 - GUI

Formulario hecho en Java con NetBeans para guardar y mostrar los datos de un participante: matrícula, nombres, apellidos y cuatrimestre cursado.

## Cómo funciona

El programa tiene dos clases:

- **ProcesarDatos:** guarda los datos en atributos privados. Tiene el método `capturarDatos()` para recibirlos y `presentarDatos()` para devolverlos en texto.
- **InterfazParticipante:** es la ventana. Tiene cuatro campos de texto y dos botones. "Capturar" guarda lo escrito y "Presentar" lo muestra en una ventana emergente.

## Estructura

    Tarea4.1_GUI/
    ├── src/
    │   └── principal/
    │       ├── InterfazParticipante.java
    │       ├── InterfazParticipante.form
    │       └── ProcesarDatos.java
    └── README.md

## Cómo ejecutarlo

Abrir el proyecto en NetBeans y correr el archivo `InterfazParticipante.java`.
