package ipc1v_proyecto1_g25;

import java.util.Scanner;

public class GestionOrdenes {

    static Scanner sc = new Scanner(System.in);
    static Orden[] ordenes = new Orden[50];

    static int posX = 0;
    static int posY = 0;
    static String ordenPausada = null;

    static String[] historial = new String[200];
    static int contadorHistorial = 0;

    public static void registrarOrden() {

        System.out.print("ID de la orden: ");
        String id = sc.nextLine();

        if (existeOrden(id)) {
            System.out.println("Error: el ID ya existe.");
            return;
        }

        System.out.print("Descripcion: ");
        String descripcion = sc.nextLine();

        System.out.print("Peso del paquete: ");
        double peso = Double.parseDouble(sc.nextLine());

        System.out.print("Destino X: ");
        int x = Integer.parseInt(sc.nextLine());

        System.out.print("Destino Y: ");
        int y = Integer.parseInt(sc.nextLine());

        if (x < 0 || x > 9 || y < 0 || y > 9) {
            System.out.println("Error: las coordenadas deben estar entre 0 y 9.");
            return;
        }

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
            agregarHistorial("Orden " + id + " registrada.");
        } else {
            System.out.println("No hay espacio disponible.");
        }
    }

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
                System.out.println("Vehiculo: " + ordenes[i].getIdVehiculoAsignado());
                System.out.println("------------------------");
            }
        }

        if (!hayOrdenes) {
            System.out.println("No hay ordenes registradas.");
        }
    }

    public static void buscarOrden() {

        System.out.print("Ingrese el ID de la orden: ");
        String idBuscar = sc.nextLine();

        Orden orden = obtenerOrden(idBuscar);

        if (orden == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        System.out.println("\nID: " + orden.getIdOrden());
        System.out.println("Descripcion: " + orden.getDescripcion());
        System.out.println("Peso: " + orden.getPesoPaquete());
        System.out.println("Destino: (" + orden.getDestinoX() + "," + orden.getDestinoY() + ")");
        System.out.println("Estado: " + orden.getEstado());
        System.out.println("Vehiculo: " + orden.getIdVehiculoAsignado());
    }

    public static void modificarOrden() {

        System.out.print("Ingrese el ID de la orden: ");
        String idBuscar = sc.nextLine();

        Orden orden = obtenerOrden(idBuscar);

        if (orden == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        if (!orden.getEstado().equalsIgnoreCase("Pendiente")) {
            System.out.println("Solo se pueden modificar ordenes pendientes.");
            return;
        }

        System.out.print("Nueva descripcion: ");
        String descripcion = sc.nextLine();

        System.out.print("Nuevo peso: ");
        double peso = Double.parseDouble(sc.nextLine());

        System.out.print("Nuevo destino X: ");
        int x = Integer.parseInt(sc.nextLine());

        System.out.print("Nuevo destino Y: ");
        int y = Integer.parseInt(sc.nextLine());

        if (x < 0 || x > 9 || y < 0 || y > 9) {
            System.out.println("Error: las coordenadas deben estar entre 0 y 9.");
            return;
        }

        orden.setDescripcion(descripcion);
        orden.setPesoPaquete(peso);
        orden.setDestinoX(x);
        orden.setDestinoY(y);

        System.out.println("Orden modificada correctamente.");
    }

    public static void asignarVehiculo() {

        System.out.print("Ingrese el ID de la orden: ");
        String idBuscar = sc.nextLine();

        Orden orden = obtenerOrden(idBuscar);

        if (orden == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        if (!orden.getEstado().equalsIgnoreCase("Pendiente")) {
            System.out.println("Solo se pueden asignar ordenes pendientes.");
            return;
        }

        System.out.print("Ingrese el ID del vehiculo: ");
        String idVehiculo = sc.nextLine();

        Vehiculo vehiculo = GestionVehiculos.buscarVehiculo(idVehiculo);

        if (vehiculo == null) {
            System.out.println("Error: el vehiculo no existe.");
            return;
        }

        if (!vehiculo.getEstado().equalsIgnoreCase("Disponible")) {
            System.out.println("Error: el vehiculo no esta disponible.");
            return;
        }

        double cargaActual = calcularCargaVehiculo(idVehiculo);
        double nuevaCarga = cargaActual + orden.getPesoPaquete();

        if (nuevaCarga > vehiculo.getCapacidadMax()) {
            System.out.println("Alerta de sobrecarga: la orden supera la capacidad del camion.");
            return;
        }

        orden.setIdVehiculoAsignado(idVehiculo);
        orden.setEstado("Asignada");

        System.out.println("Vehiculo asignado correctamente.");
        agregarHistorial("Vehiculo " + idVehiculo + " asignado a " + orden.getIdOrden());
    }

    public static void desasignarVehiculo() {

        System.out.print("Ingrese el ID de la orden: ");
        String idBuscar = sc.nextLine();

        Orden orden = obtenerOrden(idBuscar);

        if (orden == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        if (orden.getEstado().equalsIgnoreCase("En Ruta")) {
            System.out.println("No se puede desasignar una orden en ruta.");
            return;
        }

        if (orden.getIdVehiculoAsignado() == null) {
            System.out.println("La orden no tiene vehiculo asignado.");
            return;
        }

        orden.setIdVehiculoAsignado(null);
        orden.setEstado("Pendiente");

        System.out.println("Vehiculo desasignado correctamente.");
        agregarHistorial("Vehiculo desasignado de " + orden.getIdOrden());
    }

    public static void simularDespacho() {

        System.out.print("Ingrese ID de la orden: ");
        String idBuscar = sc.nextLine();

        Orden orden = obtenerOrden(idBuscar);

        if (orden == null) {
            System.out.println("Orden no encontrada.");
            return;
        }

        if (orden.getIdVehiculoAsignado() == null) {
            System.out.println("La orden no tiene vehiculo asignado.");
            return;
        }

        Vehiculo vehiculo = GestionVehiculos.buscarVehiculo(orden.getIdVehiculoAsignado());

        if (vehiculo == null) {
            System.out.println("El vehiculo asignado no existe.");
            return;
        }

        orden.setEstado("En Ruta");
        vehiculo.setEstado("En Ruta");

        int x;
        int y;

        if (ordenPausada != null && ordenPausada.equalsIgnoreCase(orden.getIdOrden())) {
            x = posX;
            y = posY;
        } else {
            x = 0;
            y = 0;
        }

        while (x != orden.getDestinoX() || y != orden.getDestinoY()) {

            mostrarMapa(x, y, orden.getDestinoX(), orden.getDestinoY());

            System.out.println();
            System.out.println("ENTER para avanzar o escriba SALIR");

            String entrada = sc.nextLine();

            if (entrada.equalsIgnoreCase("SALIR")) {

                posX = x;
                posY = y;
                ordenPausada = orden.getIdOrden();

                System.out.println("Viaje pausado.");
                return;
            }

            if (x < orden.getDestinoX()) {
                x++;
            } else if (x > orden.getDestinoX()) {
                x--;
            }

            if (y < orden.getDestinoY()) {
                y++;
            } else if (y > orden.getDestinoY()) {
                y--;
            }
        }

        mostrarMapa(x, y, orden.getDestinoX(), orden.getDestinoY());

        posX = 0;
        posY = 0;
        ordenPausada = null;

        orden.setEstado("Entregada");
        vehiculo.setEstado("Disponible");

        agregarHistorial("Orden " + orden.getIdOrden() + " entregada correctamente.");

        System.out.println("Entrega completada correctamente.");
    }

    public static void mostrarMapa(int vehiculoX, int vehiculoY, int destinoX, int destinoY) {

        for (int i = 0; i < 10; i++) {

            for (int j = 0; j < 10; j++) {

                if (i == vehiculoY && j == vehiculoX) {
                    System.out.print("V ");
                } else if (i == destinoY && j == destinoX) {
                    System.out.print("X ");
                } else if (i == 0 && j == 0) {
                    System.out.print("H ");
                } else {
                    System.out.print(". ");
                }
            }

            System.out.println();
        }
    }

    public static double calcularCargaVehiculo(String idVehiculo) {

        double carga = 0;

        for (int i = 0; i < ordenes.length; i++) {

            if (ordenes[i] != null
                    && ordenes[i].getIdVehiculoAsignado() != null
                    && ordenes[i].getIdVehiculoAsignado().equalsIgnoreCase(idVehiculo)
                    && !ordenes[i].getEstado().equalsIgnoreCase("Entregada")) {

                carga += ordenes[i].getPesoPaquete();
            }
        }

        return carga;
    }

    public static boolean existeOrden(String id) {

        for (int i = 0; i < ordenes.length; i++) {

            if (ordenes[i] != null
                    && ordenes[i].getIdOrden().equalsIgnoreCase(id)) {

                return true;
            }
        }

        return false;
    }

    public static Orden obtenerOrden(String id) {

        for (int i = 0; i < ordenes.length; i++) {

            if (ordenes[i] != null
                    && ordenes[i].getIdOrden().equalsIgnoreCase(id)) {

                return ordenes[i];
            }
        }

        return null;
    }

    private static int buscarPosicionLibre() {

        for (int i = 0; i < ordenes.length; i++) {

            if (ordenes[i] == null) {
                return i;
            }
        }

        return -1;
    }

    public static void agregarHistorial(String mensaje) {

        if (contadorHistorial < historial.length) {
            historial[contadorHistorial] = mensaje;
            contadorHistorial++;
        }
    }

    public static void mostrarHistorial() {

        if (contadorHistorial == 0) {
            System.out.println("No hay historial.");
            return;
        }

        for (int i = 0; i < contadorHistorial; i++) {
            System.out.println(historial[i]);
        }
    }
}