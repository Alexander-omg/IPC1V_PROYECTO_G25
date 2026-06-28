package Controlador;

import Modelo.Patron;
import java.util.ArrayList;

public class ControladorPatrones {

    private ArrayList<Patron> listaPatrones;

    public ControladorPatrones() {
        listaPatrones = new ArrayList<>();
    }

    public void agregarPatron(Patron patron) {
        listaPatrones.add(patron);
    }

    public ArrayList<Patron> getListaPatrones() {
        return listaPatrones;
    }
}