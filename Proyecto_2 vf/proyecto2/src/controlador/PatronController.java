package controlador;

import modelo.Patron;
import modelo.SistemaData;
import java.io.*;

public class PatronController {
    
    public static boolean agregarPatron(String codigo, String nombre, String patronStr) {
        for (Patron p : SistemaData.patrones) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return false; 
            }
        }
        Patron nuevo = new Patron(codigo, nombre, patronStr);
        SistemaData.patrones.add(nuevo);
        return true;
    }

    public static boolean eliminarPatron(String codigo) {
        for (int i = 0; i < SistemaData.patrones.size(); i++) {
            if (SistemaData.patrones.get(i).getCodigo().equalsIgnoreCase(codigo)) {
                SistemaData.patrones.remove(i);
                return true;
            }
        }
        return false;
    }

    public static int cargarPatronesCSV(File archivo) {
        int contador = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean primeraLinea = true;
            while ((linea = br.readLine()) != null) {
                if (primeraLinea) {
                    primeraLinea = false; 
                    continue;
                }
                String[] tokens = linea.split(",");
                if (tokens.length >= 3) {
                    String codigo = tokens[0].trim();
                    String nombre = tokens[1].trim();
                    String patronStr = tokens[2].trim();
                    if (agregarPatron(codigo, nombre, patronStr)) {
                        contador++;
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return contador;
    }

    public static void generarHTML(Patron p) {
        String nombreArchivo = "Patron_" + p.getCodigo() + ".html";
        try (PrintWriter pw = new PrintWriter(new FileWriter(nombreArchivo))) {
            pw.println("<!DOCTYPE html>");
            pw.println("<html>");
            pw.println("<head>");
            pw.println("<title>Patrón " + p.getCodigo() + "</title>");
            pw.println("<style>");
            pw.println("body { font-family: Arial, sans-serif; margin: 20px; }");
            pw.println("table { border-collapse: collapse; margin-top: 20px; }");
            pw.println("td { width: 50px; height: 50px; border: 2px solid #333; text-align: center; font-size: 17px; font-weight: bold; }");
            pw.println(".uno { background-color: #CCFFCC; color: #006600; }");
            pw.println(".cero { background-color: #FFFFFF; color: #666666; }");
            pw.println("</style>");
            pw.println("</head>");
            pw.println("<body>");
            pw.println("<h2>Visualización de Matrón de Enfermedad</h2>");
            pw.println("<p><strong>Nombre:</strong> " + p.getNombre() + "</p>");
            pw.println("<p><strong>Código Único:</strong> " + p.getCodigo() + "</p>");
            pw.println("<table>");
            int[][] matriz = p.getMatriz();
            for (int i = 0; i < matriz.length; i++) {
                pw.println("<tr>");
                for (int j = 0; j < matriz[i].length; j++) {
                    String clase = (matriz[i][j] == 1) ? "uno" : "cero";
                    pw.println("<td class='" + clase + "'>" + matriz[i][j] + "</td>");
                }
                pw.println("</tr>");
            }
            pw.println("</table>");
            pw.println("</body>");
            pw.println("</html>");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}