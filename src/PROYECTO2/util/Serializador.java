package PROYECTO2.util;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Serializador {

    public static void guardarObjeto(String ruta, Object objeto) {
        try {
            ObjectOutputStream salida = new ObjectOutputStream(
                    new FileOutputStream(ruta)
            );

            salida.writeObject(objeto);
            salida.close();

        } catch (Exception e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public static Object cargarObjeto(String ruta) {
        try {
            ObjectInputStream entrada = new ObjectInputStream(
                    new FileInputStream(ruta)
            );

            Object objeto = entrada.readObject();
            entrada.close();

            return objeto;

        } catch (Exception e) {
            System.out.println("Error al cargar: " + e.getMessage());
            return null;
        }
    }
}