package PROYECTO2.controlador;

import PROYECTO2.modelo.Investigador;
import java.util.ArrayList;


public class ControladorInvestigador {

    private ArrayList<Investigador> investigadores = new ArrayList<>();

    public boolean agregarInvestigador(Investigador investigador) {
        if (buscarInvestigador(investigador.getCodigo()) != null) {
            return false;
        }

        investigadores.add(investigador);
        return true;
    }

    public Investigador buscarInvestigador(String codigo) {
        for (Investigador inv : investigadores) {
            if (inv.getCodigo().equals(codigo)) {
                return inv;
            }
        }
        return null;
    }

    public boolean modificarInvestigador(String codigo, String nombre, String genero, String contrasena) {
        Investigador inv = buscarInvestigador(codigo);

        if (inv != null) {
            inv.setNombre(nombre);
            inv.setGenero(genero);
            inv.setContrasena(contrasena);
            return true;
        }

        return false;
    }

    public boolean eliminarInvestigador(String codigo) {
        Investigador inv = buscarInvestigador(codigo);

        if (inv != null) {
            investigadores.remove(inv);
            return true;
        }

        return false;
    }

    public ArrayList<Investigador> getInvestigadores() {
        return investigadores;
    }
}