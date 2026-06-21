# Proyecto 1 - PonchiTruck

# 1. Datos Generales

**Nombre del Proyecto:** PonchiTruck

**Curso:** Introducción a la Programación y Computación 1

**Sección:** E

**Grupo:** 25

### Integrantes

| Nombre                    | Carné     |
| ------------------------- | --------- |
| Luis Arcángel García Ríos | 202402098 |
| Alexander Rene Rodas      | 202306668 |

---

# 2. Descripción de la Solución

PonchiTruck es un sistema desarrollado en Java para resolver el problema de gestión logística de una empresa de transporte. La aplicación permite administrar una flota de vehículos, registrar órdenes de entrega, asignar pedidos a camiones y realizar simulaciones de despacho dentro de un mapa representado mediante una matriz bidimensional.

La solución fue implementada utilizando el paradigma de Programación Orientada a Objetos. Se crearon clases independientes para representar vehículos y órdenes, permitiendo encapsular la información y facilitar la administración de los datos. El sistema también incorpora validaciones de capacidad de carga, control de estados, simulación de movimiento y generación de reportes HTML para el seguimiento de las operaciones.

---

# 3. Estructuras de Datos Utilizadas

## Arreglo de Vehículos

```java
static Vehiculo[] vehiculos = new Vehiculo[25];
```

Se utiliza para almacenar todos los vehículos registrados en el sistema. Su tamaño es fijo de 25 posiciones, cumpliendo con las restricciones establecidas en el proyecto.

---

## Arreglo de Órdenes

```java
static Orden[] ordenes = new Orden[50];
```

Se utiliza para almacenar todas las órdenes de entrega registradas. El tamaño del arreglo es fijo de 50 posiciones.

---

## Matriz Bidimensional

```java
char[][] mapa = new char[10][10];
```

La matriz representa el área de trabajo utilizada durante la simulación de despacho. Cada posición de la matriz corresponde a una coordenada del mapa, donde se muestran el vehículo, el destino y los espacios libres.

---

# 4. Modelo de Clases

## Clase Vehiculo

La clase Vehiculo representa cada unidad de transporte disponible dentro del sistema.

### Atributos privados

```java
private String id;
private String marca;
private String modelo;
private double capacidadMax;
private String estado;
private String imagen;
```

Estos atributos almacenan la información necesaria para identificar y administrar cada vehículo.

---

## Clase Orden

La clase Orden representa cada pedido de entrega registrado.

### Atributos privados

```java
private String idOrden;
private String descripcion;
private double pesoPaquete;
private int destinoX;
private int destinoY;
private String estado;
private String idVehiculoAsignado;
```

### Funcionamiento de idVehiculoAsignado

El atributo idVehiculoAsignado permite relacionar una orden con un vehículo específico. En lugar de almacenar directamente un objeto Vehiculo, se guarda el identificador del vehículo asignado. Esto permite buscar posteriormente el camión correspondiente y calcular la carga acumulada asociada a dicho vehículo.

---

# 5. Lógica y Algoritmos Principales

## Algoritmo de Ordenamiento

Para ordenar los vehículos por marca o capacidad se utiliza una copia temporal del arreglo original.

```java
Vehiculo[] copia = copiarVehiculos();

for (int i = 0; i < copia.length - 1; i++) {
    for (int j = 0; j < copia.length - 1 - i; j++) {

        if (copia[j] != null && copia[j + 1] != null) {

            if (copia[j].getMarca().compareToIgnoreCase(
                copia[j + 1].getMarca()) > 0) {

                Vehiculo temp = copia[j];
                copia[j] = copia[j + 1];
                copia[j + 1] = temp;
            }
        }
    }
}
```

Se utiliza una copia para evitar modificar el orden real del arreglo principal de vehículos.

---

## Algoritmo de Eliminación

Al eliminar un vehículo se desplazan los elementos hacia la izquierda para evitar espacios vacíos dentro del arreglo.

```java
for (int j = i; j < vehiculos.length - 1; j++) {
    vehiculos[j] = vehiculos[j + 1];
}

vehiculos[vehiculos.length - 1] = null;
```

De esta forma se mantiene la continuidad de los datos almacenados.

---

## Validación de Carga Acumulada

La validación de carga verifica que el peso total de las órdenes asignadas a un vehículo no exceda su capacidad máxima.

```java
double carga = 0;

for (int i = 0; i < ordenes.length; i++) {

    if (ordenes[i] != null &&
        ordenes[i].getIdVehiculoAsignado() != null &&
        ordenes[i].getIdVehiculoAsignado()
        .equalsIgnoreCase(idVehiculo)) {

        carga += ordenes[i].getPesoPaquete();
    }
}
```

El algoritmo recorre todas las órdenes y suma los pesos correspondientes al vehículo seleccionado.

---

## Lógica de Movimiento en la Matriz

Durante la simulación, el vehículo se mueve comparando su posición actual con la posición destino.

```java
if (x < destinoX) {
    x++;
}
else if (x > destinoX) {
    x--;
}
else if (y < destinoY) {
    y++;
}
else if (y > destinoY) {
    y--;
}
```

El movimiento se realiza paso a paso hasta alcanzar la coordenada de destino.

---

# 6. Control de Versiones (Git y GitHub)

## Aportes de Luis Arcángel García Ríos

004f405 (HEAD -> luis, origin/luis) Implementacion de simulacion de despacho y a
justes de los metodos
9ef1875 Modificacion de ordenes
7a67bac Cambio de estado de orden
fa68c37 Busqueda de orden por ID
1a45f7d Funcionalidad de registro de ordenes
32b6c6c Avances de hoy en Orden y Main
9957794 Proyecto NetBeans base y clase Orden
fff54ed (origin/main, origin/HEAD, main) Initial commit

## Aportes de Alexander Rodas
4626c5b (origin/Alex) Integracion completa de vehiculos y ordenes
475ae38 Merge branch 'luis' of https://github.com/Alexander-omg/IPC1V_PROYECTO_G25 into Alex
ad9cd80 Modulo vehiculos finalizado
410c493 Reporte HTML de flota implementado
6ed8209 Carga masiva CSV implementada
7b89333 CRUD de vehiculos completo
2fbf30c Corregir submodulo accidental
d43a562 Primer commit del proyecto
fff54ed Initial commit

---

## Aportes de Alexander Rene Rodas

| Commit  | Descripción                            |
| ------- | -------------------------------------- |
| XXXXXXX | Implementación del módulo de vehículos |
| XXXXXXX | Ordenamiento de vehículos              |
| XXXXXXX | Carga masiva CSV                       |
| XXXXXXX | Reportes HTML                          |
| XXXXXXX | Integración final del sistema          |

---

# Conclusiones

El proyecto PonchiTruck permitió aplicar conceptos fundamentales de Programación Orientada a Objetos, manejo de arreglos estáticos, algoritmos de ordenamiento, validaciones y simulaciones dentro de un entorno logístico. La integración de vehículos y órdenes permitió desarrollar una solución funcional para la administración de operaciones de transporte.

