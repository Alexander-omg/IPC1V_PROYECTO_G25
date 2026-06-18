package orden;

import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static Orden[] ordenes = new Orden[50];

public static void main(String[] args) {

    int opcion;

    do {
        System.out.println("\n===== PONCHITRUCK =====");
        System.out.println("1. Registrar Orden");
        System.out.println("2. Mostrar Ordenes");
        System.out.println("3. Buscar Orden");
        System.out.println("4. Cambiar Estado");
        System.out.println("5. Asignar Vehiculo");
        System.out.println("6. Desasignar Vehiculo");
        System.out.println("7. Modificar Orden");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opcion: ");

        opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {

            case 1:
                registrarOrden();
                break;

            case 2:
                mostrarOrdenes();
                break;

             case 3:
                buscarOrden();
                break;

            case 4:
                cambiarEstadoOrden();
                break;

             case 5:
                asignarVehiculo();
                break;
             
             case 6:
                desasignarVehiculo();
                break;
            
             case 7:
                modificarOrden();
                break;

             case 8:
                System.out.println("Saliendo...");
                break;

            default:
                System.out.println("Opcion invalida.");
        }

    } while (opcion != 8);
}
//Registro de Orden//
   public static void registrarOrden() {

    System.out.print("ID de la orden: ");
    String id = sc.nextLine();

    System.out.print("Descripcion: ");
    String descripcion = sc.nextLine();

    System.out.print("Peso del paquete: ");
    double peso = sc.nextDouble();

    System.out.print("Destino X: ");
    int x = sc.nextInt();

    System.out.print("Destino Y: ");
    int y = sc.nextInt();

    sc.nextLine();

    Orden nuevaOrden = new Orden(
            id,
            descripcion,
            peso,
            x,
            y,
            "Pendiente",
            null
    );

    int pos = buscarPosicionLibre();

    if (pos != -1) {
        ordenes[pos] = nuevaOrden;
        System.out.println("Orden registrada correctamente.");
    } else {
        System.out.println("No hay espacio disponible.");
    }
}
   //Mostrar Orden//
   public static void mostrarOrdenes() {

    boolean hayOrdenes = false;

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null) {

            hayOrdenes = true;

            System.out.println("\nID: " + ordenes[i].getIdOrden());
            System.out.println("Descripcion: " + ordenes[i].getDescripcion());
            System.out.println("Peso: " + ordenes[i].getPesoPaquete());
            System.out.println("Destino: (" + ordenes[i].getDestinoX()
                    + "," + ordenes[i].getDestinoY() + ")");
            System.out.println("Estado: " + ordenes[i].getEstado());
            System.out.println("------------------------");
            System.out.println("Vehiculo: "
        + ordenes[i].getIdVehiculoAsignado());
        }
    }

    if (!hayOrdenes) {
        System.out.println("No hay ordenes registradas.");
    }
}
   private static int buscarPosicionLibre() {

    for (int i = 0; i < ordenes.length; i++) {
        if (ordenes[i] == null) {
            return i;
        }
    }

    return -1;
}
   //Modificar Orden//
   public static void modificarOrden() {

    System.out.print("Ingrese el ID de la orden: ");
    String idBuscar = sc.nextLine();

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null &&
            ordenes[i].getIdOrden().equalsIgnoreCase(idBuscar)) {

            if (ordenes[i].getEstado().equalsIgnoreCase("En Ruta")) {
                System.out.println("No se puede modificar una orden en ruta.");
                return;
            }

            System.out.print("Nueva descripcion: ");
            String descripcion = sc.nextLine();

            System.out.print("Nuevo peso: ");
            double peso = sc.nextDouble();

            System.out.print("Nuevo destino X: ");
            int x = sc.nextInt();

            System.out.print("Nuevo destino Y: ");
            int y = sc.nextInt();
            sc.nextLine();

            ordenes[i].setDescripcion(descripcion);
            ordenes[i].setPesoPaquete(peso);
            ordenes[i].setDestinoX(x);
            ordenes[i].setDestinoY(y);

            System.out.println("Orden modificada correctamente.");
            return;
        }
    }

    System.out.println("Orden no encontrada.");
}
   //Busqueda de Orden//
   public static void buscarOrden() {

    System.out.print("Ingrese el ID de la orden: ");
    String idBuscar = sc.nextLine();

    boolean encontrada = false;

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null &&
            ordenes[i].getIdOrden().equalsIgnoreCase(idBuscar)) {

            encontrada = true;

            System.out.println("\nID: " + ordenes[i].getIdOrden());
            System.out.println("Descripcion: " + ordenes[i].getDescripcion());
            System.out.println("Peso: " + ordenes[i].getPesoPaquete());
            System.out.println("Estado: " + ordenes[i].getEstado());

            break;
        }
    }

    if (!encontrada) {
        System.out.println("Orden no encontrada.");
    }
}
   //Cambio de Estado//
   public static void cambiarEstadoOrden() {

    System.out.print("Ingrese el ID de la orden: ");
    String idBuscar = sc.nextLine();

    boolean encontrada = false;

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null &&
            ordenes[i].getIdOrden().equalsIgnoreCase(idBuscar)) {

            encontrada = true;

            System.out.println("1. Pendiente");
            System.out.println("2. En Ruta");
            System.out.println("3. Entregada");
            System.out.print("Seleccione el nuevo estado: ");

            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    ordenes[i].setEstado("Pendiente");
                    break;
                case 2:
                    ordenes[i].setEstado("En Ruta");
                    break;
                case 3:
                    ordenes[i].setEstado("Entregada");
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    return;
            }

            System.out.println("Estado actualizado correctamente.");
            break;
        }
    }

    if (!encontrada) {
        System.out.println("Orden no encontrada.");
    }
}
   //Asignacion de Vehiculo
   public static void asignarVehiculo() {

    System.out.print("Ingrese el ID de la orden: ");
    String idBuscar = sc.nextLine();

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null &&
            ordenes[i].getIdOrden().equalsIgnoreCase(idBuscar)) {

            System.out.print("Ingrese el ID del vehiculo: ");
            String idVehiculo = sc.nextLine();

            ordenes[i].setIdVehiculoAsignado(idVehiculo);

            System.out.println("Vehiculo asignado correctamente.");
            return;
        }
    }

    System.out.println("Orden no encontrada.");
}
   public static void desasignarVehiculo() {

    System.out.print("Ingrese el ID de la orden: ");
    String idBuscar = sc.nextLine();

    for (int i = 0; i < ordenes.length; i++) {

        if (ordenes[i] != null &&
            ordenes[i].getIdOrden().equalsIgnoreCase(idBuscar)) {

            if (ordenes[i].getIdVehiculoAsignado() == null) {
                System.out.println("La orden no tiene vehiculo asignado.");
                return;
            }

            ordenes[i].setIdVehiculoAsignado(null);

            System.out.println("Vehiculo desasignado correctamente.");
            return;
        }
    }

    System.out.println("Orden no encontrada.");
}
}