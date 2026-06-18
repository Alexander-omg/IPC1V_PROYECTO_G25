package ipc1v_proyecto1_g25;

import java.util.Scanner;

public class GestionVehiculos {

    static Vehiculo[] vehiculos = new Vehiculo[25];
    static Scanner sc = new Scanner(System.in);

    public static void cargarPrueba() {

        vehiculos[0] = new Vehiculo(
                "V01",
                "Toyota",
                "Dyna",
                3000,
                "Disponible",
                "toyota.jpg"
        );

        vehiculos[1] = new Vehiculo(
                "V02",
                "Ford",
                "F350",
                2800,
                "Disponible",
                "ford.jpg"
        );
    }

    public static void mostrarVehiculos() {

        for (int i = 0; i < vehiculos.length; i++) {

            if (vehiculos[i] != null) {

                System.out.println("ID: " + vehiculos[i].getId());
                System.out.println("Marca: " + vehiculos[i].getMarca());
                System.out.println("Modelo: " + vehiculos[i].getModelo());
                System.out.println("Capacidad: " + vehiculos[i].getCapacidadMax());
                System.out.println("Estado: " + vehiculos[i].getEstado());
                System.out.println("--------------------");
            }
        }
    }

    public static Vehiculo buscarVehiculo(String id) {

        for (int i = 0; i < vehiculos.length; i++) {

            if (vehiculos[i] != null && vehiculos[i].getId().equalsIgnoreCase(id)) {
                return vehiculos[i];
            }
        }

        return null;
    }

    public static void agregarVehiculo() {

        System.out.print("Ingrese ID: ");
        String id = sc.nextLine();

        if (buscarVehiculo(id) != null) {
            System.out.println("Error: El ID ya existe.");
            return;
        }

        System.out.print("Ingrese Marca: ");
        String marca = sc.nextLine();

        System.out.print("Ingrese Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Ingrese Capacidad: ");
        double capacidad = Double.parseDouble(sc.nextLine());

        System.out.print("Ingrese Estado: ");
        String estado = sc.nextLine();

        System.out.print("Ingrese Imagen: ");
        String imagen = sc.nextLine();

        for (int i = 0; i < vehiculos.length; i++) {

            if (vehiculos[i] == null) {

                vehiculos[i] = new Vehiculo(
                        id,
                        marca,
                        modelo,
                        capacidad,
                        estado,
                        imagen
                );

                System.out.println("Vehículo agregado correctamente.");
                return;
            }
        }

        System.out.println("No hay espacio disponible.");
    }
    public static void modificarVehiculo() {

    System.out.print("Ingrese ID del vehículo a modificar: ");
    String id = sc.nextLine();

    Vehiculo v = buscarVehiculo(id);

    if (v == null) {
        System.out.println("Vehículo no encontrado.");
        return;
    }

    if (v.getEstado().equalsIgnoreCase("En Ruta")) {
        System.out.println("Operación denegada: El vehículo está en tránsito.");
        return;
    }

    System.out.print("Nueva marca: ");
    v.setMarca(sc.nextLine());

    System.out.print("Nuevo modelo: ");
    v.setModelo(sc.nextLine());

    System.out.print("Nueva capacidad: ");
    v.setCapacidadMax(Double.parseDouble(sc.nextLine()));

    System.out.print("Nuevo estado: ");
    v.setEstado(sc.nextLine());

    System.out.print("Nueva imagen: ");
    v.setImagen(sc.nextLine());

    System.out.println("Vehículo modificado correctamente.");
}
     public static void eliminarVehiculo() {
        System.out.print("Ingrese ID del vehículo a eliminar: ");
        String id = sc.nextLine();

        for (int i = 0; i < vehiculos.length; i++) {

            if (vehiculos[i] != null && vehiculos[i].getId().equalsIgnoreCase(id)) {

                if (vehiculos[i].getEstado().equalsIgnoreCase("En Ruta")) {
                    System.out.println("Operación denegada: El vehículo está en tránsito.");
                    return;
                }

                for (int j = i; j < vehiculos.length - 1; j++) {
                    vehiculos[j] = vehiculos[j + 1];
                }

                vehiculos[vehiculos.length - 1] = null;

                System.out.println("Vehículo eliminado correctamente.");
                return;
            }
        }

        System.out.println("Vehículo no encontrado.");
    }   
}
