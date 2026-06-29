# Proyecto 2 - Sistema de Gestión de Experimentos

## Datos Generales

Curso: Introducción a la Programación y Computación 1

Sección: E

Grupo: 25

### Integrantes

| Nombre | Carné |
|---------|--------|
| Luis Arcángel García Ríos | 202402098 |
| Alexander Rene Rodas | 202306668 |

---

# Descripción

Sistema desarrollado en Java utilizando el patrón MVC para administrar patrones,
muestras e investigadores. El sistema permite cargar información mediante archivos
CSV, asignar experimentos, analizar matrices utilizando operaciones matemáticas,
generar reportes HTML y visualizar el proceso mediante una animación implementada
con Threads.

---

# División del patrón MVC

## Modelo

Aquí se encuentran las clases encargadas de representar la información del sistema.

- Patron.java
- Muestra.java
- Investigador.java
- Resultado.java

Cada clase almacena únicamente datos y métodos de acceso (getters y setters).

---

## Vista

La carpeta Vista contiene todas las interfaces gráficas desarrolladas con Java Swing.

Entre ellas:

- Gestión de Patrones
- Asignación de Experimentos
- Análisis de Experimentos

Estas ventanas permiten la interacción del usuario con el sistema.

---

## Controlador

Los controladores realizan la comunicación entre la Vista y el Modelo.

- ControladorPatrones
- ControladorMuestras
- ControladorResultados

Aquí se implementa la lógica para registrar, modificar, eliminar y consultar la información.

---

# Fragmento de Código 1
## Algoritmo de análisis de matrices

(colocamos el método principal de AlgoritmoMatrices)

Explicación:

Este algoritmo realiza las operaciones solicitadas en el proyecto.

1. Multiplica la matriz por 3.
2. Multiplica la matriz por 7.
3. Multiplica ambas matrices.
4. Aplica módulo 2.
5. Compara el resultado con el patrón.

---

# Fragmento de Código 2
## Animación utilizando Threads

(colocamos el método del hilo)

Explicación:

Se utiliza un Thread para mostrar paso a paso el recorrido del análisis,
actualizando la interfaz gráfica sin bloquear la ejecución del programa.

---
