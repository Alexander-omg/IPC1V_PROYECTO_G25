package Controlador;

import Modelo.Muestra;
import java.util.ArrayList;

/**
 * Controlador de Muestras.
 *
 * NOTA: Esta clase contiene únicamente lo necesario para el módulo de
 * Análisis de Experimentos del investigador (filtrar muestras asignadas,
 * buscar por código y actualizar estado). El CRUD completo de muestras
 * (crear, eliminar, carga masiva CSV, generación de HTML) es tarea de
 * Investigador 1 y puede ampliarse aquí sin afectar estos métodos.
 */
public class ControladorMuestras {

    private ArrayList<Muestra> listaMuestras;

    public ControladorMuestras() {
        listaMuestras = new ArrayList<>();
    }

    public void agregarMuestra(Muestra muestra) {
        listaMuestras.add(muestra);
    }

    public ArrayList<Muestra> getListaMuestras() {
        return listaMuestras;
    }

    public Muestra buscarPorCodigo(String codigo) {
        for (Muestra m : listaMuestras) {
            if (m.getCodigo().equalsIgnoreCase(codigo)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Devuelve las muestras asignadas a un investigador específico que
     * todavía están en estado "Ingreso" (pendientes de analizar).
     */
    public ArrayList<Muestra> getMuestrasPendientesDeInvestigador(String codigoInvestigador) {
        ArrayList<Muestra> resultado = new ArrayList<>();
        for (Muestra m : listaMuestras) {
            if (codigoInvestigador.equalsIgnoreCase(m.getInvestigadorAsignado())
                    && "Ingreso".equalsIgnoreCase(m.getEstado())) {
                resultado.add(m);
            }
        }
        return resultado;
    }
}
