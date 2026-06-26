package PROYECTO2.controlador;

import PROYECTO2.modelo.Muestra;
import java.util.ArrayList;

public class ControladorMuestra {

    private ArrayList<Muestra> muestras = new ArrayList<>();

    public boolean agregarMuestra(Muestra muestra) {
        if (buscarMuestra(muestra.getCodigo()) != null) {
            return false;
        }

        muestras.add(muestra);
        return true;
    }

    public Muestra buscarMuestra(String codigo) {
        for (Muestra m : muestras) {
            if (m.getCodigo().equals(codigo)) {
                return m;
            }
        }
        return null;
    }

    public boolean modificarMuestra(String codigo, String descripcion, int[][] patron) {
        Muestra m = buscarMuestra(codigo);

        if (m != null) {
            m.setDescripcion(descripcion);
            m.setPatron(patron);
            return true;
        }

        return false;
    }

    public boolean eliminarMuestra(String codigo) {
        Muestra m = buscarMuestra(codigo);

        if (m != null) {
            muestras.remove(m);
            return true;
        }

        return false;
    }

    public ArrayList<Muestra> getMuestras() {
        return muestras;
    }
}