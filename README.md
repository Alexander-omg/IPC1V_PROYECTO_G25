# Proyecto 2 - Sistema de Gestión de Laboratorio

# 1. Datos Generales

**Nombre del Proyecto:** Sistema de Gestión de Laboratorio

**Curso:** Introducción a la Programación y Computación 1

**Grupo:** 25

### Integrantes

| Nombre | Carné |
| ------------------------- | --------- |
| Luis Arcángel García Ríos | 202402098 |
| Alexander Rene Rodas | 202306668 |

---

# 2. Descripción de la Solución

El Sistema de Gestión de Laboratorio es una aplicación desarrollada en Java que permite administrar patrones, muestras, investigadores y experimentos realizados dentro de un laboratorio. El sistema permite registrar información, realizar cargas masivas mediante archivos CSV, asignar experimentos a investigadores, ejecutar análisis matemáticos sobre matrices y visualizar el proceso mediante una animación en tiempo real utilizando hilos.

La solución fue implementada utilizando Programación Orientada a Objetos y la arquitectura Modelo-Vista-Controlador (MVC), permitiendo separar la lógica del sistema de la interfaz gráfica y facilitando el mantenimiento del proyecto. Además, incorpora serialización de datos, generación de reportes HTML e historial de resultados obtenidos durante los análisis.

---

# 3. Implementación del Patrón MVC

El proyecto fue desarrollado siguiendo el patrón de arquitectura Modelo-Vista-Controlador (MVC), permitiendo organizar el código en paquetes con responsabilidades específicas.

## Modelo

El paquete **Modelo** contiene las clases que representan la información principal del sistema.

Entre ellas se encuentran:

- Patron
- Muestra
- Investigador
- Resultado

Cada clase almacena los atributos correspondientes y proporciona métodos para acceder y modificar la información de los objetos.

---

## Vista

El paquete **Vista** contiene todas las interfaces gráficas desarrolladas con Java Swing.

Entre ellas se encuentran:

- Login
- Panel Administrador
- Panel Investigador
- Gestión de Patrones
- Gestión de Muestras
- Asignación de Experimentos
- Historial de Resultados
- Ventana de Animación

Estas ventanas permiten que el usuario interactúe con el sistema sin acceder directamente a la lógica del programa.

---

## Controlador

El paquete **Controlador** implementa la lógica del sistema y establece la comunicación entre la Vista y el Modelo.

Los controladores administran operaciones como:

- Registro de información.
- Búsquedas.
- Modificaciones.
- Eliminaciones.
- Administración de listas de objetos.
- Gestión de experimentos y resultados.

Esta división permitió mantener un código más organizado y facilitar el trabajo colaborativo entre los integrantes del grupo.

---

# 4. Lógica Principal

## Algoritmo de Análisis de Matrices

El sistema realiza operaciones matemáticas entre matrices cuadradas para determinar si una muestra coincide con un patrón previamente registrado.

```java
public static int[][] multiplicarMatrices(int[][] a, int[][] b) {

    int n = a.length;
    int[][] resultado = new int[n][n];

    for (int i = 0; i < n; i++) {

        for (int j = 0; j < n; j++) {

            int suma = 0;

            for (int k = 0; k < n; k++) {

                suma += a[i][k] * b[k][j];
            }

            resultado[i][j] = suma;
        }
    }

    return resultado;
}
```

### Explicación

Este algoritmo realiza la multiplicación entre dos matrices cuadradas. Posteriormente el resultado continúa siendo procesado mediante las operaciones establecidas en el proyecto hasta obtener la matriz final que será comparada con el patrón seleccionado durante el análisis del experimento.

---

## Animación del Análisis mediante Hilos

La comparación visual de las matrices se ejecuta utilizando un hilo independiente para mantener la interfaz gráfica activa durante el análisis.

```java
new Thread(() -> {

    for (int i = 0; i < matrizResultado.length; i++) {

        for (int j = 0; j < matrizResultado[0].length; j++) {

            if (matrizResultado[i][j] == matrizPatron[i][j]) {

                celdasResultado[i][j].setBackground(Color.GREEN);
                celdasPatron[i][j].setBackground(Color.GREEN);

            } else {

                celdasResultado[i][j].setBackground(Color.RED);
                celdasPatron[i][j].setBackground(Color.RED);

                return;
            }

            Thread.sleep(300);
        }
    }

}).start();
```

### Explicación

El análisis se ejecuta dentro de un hilo independiente para evitar que la interfaz gráfica deje de responder. El algoritmo compara ambas matrices celda por celda; cuando los valores coinciden se colorean de verde y cuando existe alguna diferencia se colorean de rojo, finalizando el análisis. La pausa realizada con `Thread.sleep()` permite visualizar el proceso de comparación en tiempo real.

---

# 5. Control de Versiones (Git y GitHub)

## Aportes de Luis Arcángel García Ríos

| Commit | Descripción |
| ------- | ------------------------------------------- |
| c2ee400 | Inicialización del Proyecto 2 |
| 9545c92 | Implementación del módulo inicial |
| fa9f229 | Implementación de la funcionalidad de botones |
| 6bd932e | Funcionalidad de botones |
| 6548234 | Implementación de más procedimientos |
| 57b349e | Implementación de cambios finales |
| aab2294 | Últimos cambios |

---

## Aportes de Alexander Rene Rodas

| Commit | Descripción |
| ------- | ------------------------------------------ |
| a7808e4 | Inicio del Proyecto 2 |
| 7c960cc | Estructura inicial del sistema |
| 34826cf | Implementación de botones |
| 41bb8ef | CRUD de investigadores |
| 669d17a | Implementación de carga CSV |
| 6393c7f | Serialización de datos |
| 233ea38 | Implementación de pestañas de muestras |
| 747182f | Últimos cambios |

---

# Conclusiones

El Proyecto 2 permitió aplicar conceptos fundamentales de Programación Orientada a Objetos, arquitectura Modelo-Vista-Controlador, manejo de interfaces gráficas con Java Swing, serialización de datos, carga masiva mediante archivos CSV, generación de reportes HTML, programación concurrente mediante hilos y algoritmos de procesamiento de matrices.

La integración de todos los módulos permitió desarrollar una aplicación organizada y funcional para la gestión de experimentos de laboratorio, facilitando el registro de información, el análisis de muestras y la visualización de resultados de forma eficiente.
