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
        System.out.println("2. Salir");
        System.out.print("Seleccione una opcion: ");

        opcion = sc.nextInt();
        sc.nextLine();

        switch (opcion) {

            case 1:
                registrarOrden();
                break;

            case 2:
                System.out.println("Saliendo...");
                break;

            default:
                System.out.println("Opcion invalida.");
        }

    } while (opcion != 2);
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
   private static int buscarPosicionLibre() {

    for (int i = 0; i < ordenes.length; i++) {
        if (ordenes[i] == null) {
            return i;
        }
    }

    return -1;
}
}