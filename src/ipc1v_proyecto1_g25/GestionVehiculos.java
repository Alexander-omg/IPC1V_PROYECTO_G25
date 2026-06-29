package ipc1v_proyecto1_g25;

import java.util.Scanner;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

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
            5000,
            "Disponible",
            "ford.jpg"
    );
}

public static void mostrarVehiculos() {
    mostrarVehiculos(vehiculos);
}

public static void mostrarVehiculos(Vehiculo[] arreglo) {

    for (int i = 0; i < arreglo.length; i++) {

        if (arreglo[i] != null) {

            System.out.println("ID: " + arreglo[i].getId());
            System.out.println("Marca: " + arreglo[i].getMarca());
            System.out.println("Modelo: " + arreglo[i].getModelo());
            System.out.println("Capacidad: " + arreglo[i].getCapacidadMax());
            System.out.println("Estado: " + arreglo[i].getEstado());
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
     public static Vehiculo[] copiarVehiculos() {

    Vehiculo[] copia = new Vehiculo[25];

    for (int i = 0; i < vehiculos.length; i++) {
        copia[i] = vehiculos[i];
    }

    return copia;
}
     public static void ordenarPorMarca() {

    Vehiculo[] copia = copiarVehiculos();

    for (int i = 0; i < copia.length - 1; i++) {

        for (int j = 0; j < copia.length - 1 - i; j++) {

            if (copia[j] != null && copia[j + 1] != null) {

                if (copia[j].getMarca().compareToIgnoreCase(copia[j + 1].getMarca()) > 0) {

                    Vehiculo temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
                }
            }
        }
    }

    mostrarVehiculos(copia);
}
    public static void ordenarPorCapacidad() {
        Vehiculo[] copia = copiarVehiculos();
       for (int i = 0; i < copia.length - 1; i++) {
         for (int j = 0; j < copia.length - 1 - i; j++) {
             if (copia[j] != null && copia[j + 1] != null) {
                 if (copia[j].getCapacidadMax() < copia[j + 1].getCapacidadMax()) {

                    Vehiculo temp = copia[j];
                    copia[j] = copia[j + 1];
                    copia[j + 1] = temp;
             }
         }  
       }   
    }
       mostrarVehiculos(copia);
    }
    public static void cargaMasivaVehiculos() {

    try {
        BufferedReader br = new BufferedReader(new FileReader("vehiculos.csv"));
        String linea;

        while ((linea = br.readLine()) != null) {

            String[] datos = linea.split(",");

            if (datos.length == 6) {
                                String id = datos[0];
                String marca = datos[1];
                String modelo = datos[2];
                double capacidad = Double.parseDouble(datos[3]);
                String estado = datos[4];
                String imagen = datos[5];

                if (buscarVehiculo(id) == null) {

                    for (int i = 0; i < vehiculos.length; i++) {
                        if (vehiculos[i] == null) {
                            vehiculos[i] = new Vehiculo(id, marca, modelo, capacidad, estado, imagen);
                            break;
                    }
            }
                    } else {
                    System.out.println("ID repetido ignorado: " + id);
                }
            }
        }
        br.close();
        System.out.println("Carga masiva finalizada.");

    } catch (Exception e) {
        System.out.println("Error al leer vehiculos.csv");
    }
    }
    public static void generarReporteHTMLFlota() {

    try {
        PrintWriter pw = new PrintWriter(new FileWriter("reporte_flota.html"));

        pw.println("<!DOCTYPE html>");
        pw.println("<html>");
        pw.println("<head>");
        pw.println("<meta charset='UTF-8'>");
        pw.println("<title>Reporte de Flota</title>");
        pw.println("<style>");
        pw.println("body { font-family: Arial; background: #f2f2f2; padding: 20px; }");
        pw.println("h1 { text-align: center; }");
        pw.println(".contenedor { display: flex; flex-wrap: wrap; gap: 20px; justify-content: center; }");
        pw.println(".card { background: white; width: 250px; padding: 15px; border-radius: 10px; box-shadow: 0 0 8px gray; }");
        pw.println(".card img { width: 100%; height: 150px; object-fit: cover; border-radius: 8px; }");
        pw.println(".estado { font-weight: bold; }");
        pw.println("</style>");
        pw.println("</head>");
        pw.println("<body>");
        pw.println("<h1>Catálogo Visual de la Flota Operativa</h1>");
        pw.println("<div class='contenedor'>");
        for (int i = 0; i < vehiculos.length; i++) {

            if (vehiculos[i] != null) {

                pw.println("<div class='card'>");
                pw.println("<img src='Imagenes/" + vehiculos[i].getImagen() + "' alt='Vehiculo'>");
                pw.println("<h2>" + vehiculos[i].getMarca() + " " + vehiculos[i].getModelo() + "</h2>");
                pw.println("<p><b>ID:</b> " + vehiculos[i].getId() + "</p>");
                pw.println("<p><b>Capacidad:</b> " + vehiculos[i].getCapacidadMax() + " kg</p>");
                pw.println("<p class='estado'><b>Estado:</b> " + vehiculos[i].getEstado() + "</p>");
                pw.println("</div>");
            }
        }
        pw.println("</div>");
        pw.println("</body>");
        pw.println("</html>");

        pw.close();

        System.out.println("Reporte HTML de flota generado correctamente.");

    } catch (Exception e) {
        System.out.println("Error al generar el reporte HTML.");
    }
}
    public static void buscarVehiculoConsola() {
    System.out.print("Ingrese ID del vehiculo: ");
    String id = sc.nextLine();

    Vehiculo v = buscarVehiculo(id);

    if (v == null) {
        System.out.println("Vehiculo no encontrado.");
    } else {
        System.out.println("ID: " + v.getId());
        System.out.println("Marca: " + v.getMarca());
        System.out.println("Modelo: " + v.getModelo());
        System.out.println("Capacidad: " + v.getCapacidadMax());
        System.out.println("Estado: " + v.getEstado());
    }
}
}
