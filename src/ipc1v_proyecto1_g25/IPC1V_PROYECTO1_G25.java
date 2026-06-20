package ipc1v_proyecto1_g25;

import java.util.Scanner;

public class IPC1V_PROYECTO1_G25 {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        GestionVehiculos.cargaMasivaVehiculos();

        int opcion;

        do {
            System.out.println("\n===== PONCHITRUCK CORE =====");
            System.out.println("1. Modulo Vehiculos");
            System.out.println("2. Modulo Ordenes");
            System.out.println("3. Generar Reporte HTML Flota");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    menuVehiculos();
                    break;
                case 2:
                    menuOrdenes();
                    break;
                case 3:
                    GestionVehiculos.generarReporteHTMLFlota();
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 4);
    }

    public static void menuVehiculos() {

        int opcion;

        do {
            System.out.println("\n===== MODULO VEHICULOS =====");
            System.out.println("1. Mostrar Vehiculos");
            System.out.println("2. Agregar Vehiculo");
            System.out.println("3. Modificar Vehiculo");
            System.out.println("4. Eliminar Vehiculo");
            System.out.println("5. Ordenar por Marca");
            System.out.println("6. Ordenar por Capacidad");
            System.out.println("7. Buscar Vehiculo");
            System.out.println("8. Regresar");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    GestionVehiculos.mostrarVehiculos();
                    break;
                case 2:
                    GestionVehiculos.agregarVehiculo();
                    break;
                case 3:
                    GestionVehiculos.modificarVehiculo();
                    break;
                case 4:
                    GestionVehiculos.eliminarVehiculo();
                    break;
                case 5:
                    GestionVehiculos.ordenarPorMarca();
                    break;
                case 6:
                    GestionVehiculos.ordenarPorCapacidad();
                    break;
                case 7:
                    GestionVehiculos.buscarVehiculoConsola();
                    break;
                case 8:
                    System.out.println("Regresando...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 8);
    }

    public static void menuOrdenes() {

        int opcion;

        do {
            System.out.println("\n===== MODULO ORDENES =====");
            System.out.println("1. Registrar Orden");
            System.out.println("2. Mostrar Ordenes");
            System.out.println("3. Buscar Orden");
            System.out.println("4. Modificar Orden");
            System.out.println("5. Asignar Vehiculo");
            System.out.println("6. Desasignar Vehiculo");
            System.out.println("7. Simular Despacho");
            System.out.println("8. Mostrar Historial");
            System.out.println("9. Regresar");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(sc.nextLine());

            switch (opcion) {
                case 1:
                    GestionOrdenes.registrarOrden();
                    break;
                case 2:
                    GestionOrdenes.mostrarOrdenes();
                    break;
                case 3:
                    GestionOrdenes.buscarOrden();
                    break;
                case 4:
                    GestionOrdenes.modificarOrden();
                    break;
                case 5:
                    GestionOrdenes.asignarVehiculo();
                    break;
                case 6:
                    GestionOrdenes.desasignarVehiculo();
                    break;
                case 7:
                    GestionOrdenes.simularDespacho();
                    break;
                case 8:
                    GestionOrdenes.mostrarHistorial();
                    break;
                case 9:
                    System.out.println("Regresando...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 9);
    }
}