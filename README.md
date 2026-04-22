# EXAMEN PROYECTO – MVC + POO EN JAVAFX

## Información General

Duración: 1 hora con 45 minutos 
Modalidad: Individual 
Entregable: Proyecto funcional en IntelliJ IDEA utilizando JavaFX, Scene Builder y control de versiones con Git.

---

## Objetivo

Desarrollar una aplicación en JavaFX utilizando el patrón Modelo-Vista-Controlador (MVC) que permita calcular el salario de distintos tipos de empleados, aplicando correctamente los principios de la Programación Orientada a Objetos:

- Herencia 
- Polimorfismo 
- Clase abstracta 
- Constructores 
- Encapsulamiento 

---

## Arquitectura del Sistema

El sistema debe estar estructurado en tres capas:

- Modelo 
- Vista 
- Controlador 

La lógica del negocio debe implementarse exclusivamente en la capa Modelo.

---

## Requisitos Funcionales

### Modelo

Se debe implementar una clase abstracta que represente a un empleado con las siguientes características:

- Atributos encapsulados 
- Constructor con parámetros 
- Método abstracto para el cálculo del salario 

Se deben crear al menos tres tipos de empleados que hereden de la clase base. 
Cada tipo debe implementar su propia lógica de cálculo considerando:

- Antigüedad del empleado 
- Bonificaciones 
- Condiciones específicas según el tipo de empleado 

---

### Controlador

Debe existir una clase encargada de:

- Recibir los datos desde la vista 
- Instanciar el tipo de empleado correspondiente 
- Utilizar una sola referencia del tipo base (polimorfismo) 
- Ejecutar el cálculo del salario 
- Retornar el resultado a la vista 

---

### Vista

La interfaz debe ser desarrollada en JavaFX utilizando Scene Builder y debe permitir:

- Capturar los datos del empleado 
- Seleccionar el tipo de empleado 
- Mostrar el resultado del cálculo 

La interfaz debe adaptarse dinámicamente al tipo de empleado seleccionado, habilitando o deshabilitando campos según corresponda.

La vista no debe contener lógica de negocio.

---

## Reglas

- No se permite el uso de bases de datos 
- No se permite el uso de archivos 
- No se permite copiar código entre compañeros 
- No se permite el acceso a internet durante el examen 

---

## Control de Versiones

El proyecto debe incluir:

- Un repositorio Git local 
- Un mínimo de 10 commits 
- Commits que reflejen avances reales del desarrollo 

El historial de commits será evaluado como parte del examen.

---

## Consideraciones de Diseño

- El uso de polimorfismo es obligatorio 
- No se deben realizar cálculos en la vista 
- No se debe concentrar toda la lógica en el controlador 
- La clase abstracta no puede ser instanciada directamente 

---

## Validaciones

El sistema debe manejar adecuadamente:

- Campos vacíos 
- Valores negativos 
- Selección inválida de tipo de empleado 

---

## Evaluación

Al finalizar, el alumno deberá explicar su implementación. Se evaluará:

- Comprensión del uso de polimorfismo 
- Justificación del diseño 
- Capacidad de modificar el código en tiempo real 

Si el alumno no puede explicar su implementación, se considerará que no domina el contenido.

---

## Observaciones

Este examen evalúa la comprensión de:

- Programación Orientada a Objetos 
- Separación de responsabilidades 
- Diseño de software 

El incumplimiento de estos principios será penalizado, aun cuando el sistema sea funcional.
