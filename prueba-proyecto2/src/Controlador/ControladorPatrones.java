package Controlador;

import Modelo.Patron;
import java.util.ArrayList;

public class ControladorPatrones {

    private ArrayList<Patron> listaPatrones;

    public ControladorPatrones() {
        listaPatrones = new ArrayList<>();
    }

    public boolean existeCodigo(String codigo) {
        for (Patron p : listaPatrones) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return true;
            }
        }
        return false;
    }

    public boolean agregarPatron(Patron patron) {
        if (existeCodigo(patron.getCodigo())) {
            return false;
        }
        listaPatrones.add(patron);
        return true;
    }

    public Patron buscarPorCodigo(String codigo) {
        for (Patron p : listaPatrones) {
            if (p.getCodigo().equalsIgnoreCase(codigo)) {
                return p;
            }
        }
        return null;
    }

    public boolean eliminarPatron(String codigo) {
        Patron p = buscarPorCodigo(codigo);
        if (p == null) {
            return false;
        }
        listaPatrones.remove(p);
        return true;
    }

    public ArrayList<Patron> getListaPatrones() {
        return listaPatrones;
    }
}