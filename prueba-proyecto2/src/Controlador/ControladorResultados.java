package Controlador;

import Modelo.Resultado;
import java.util.ArrayList;

public class ControladorResultados {

    private ArrayList<Resultado> listaResultados;
    private int contadorAnalisis;

    public ControladorResultados() {
        listaResultados = new ArrayList<>();
        contadorAnalisis = 0;
    }

    /**
     * Genera el siguiente número de análisis disponible (autoincremental).
     */
    public int siguienteNumeroAnalisis() {
        contadorAnalisis++;
        return contadorAnalisis;
    }

    public void agregarResultado(Resultado resultado) {
        listaResultados.add(resultado);
    }

    public ArrayList<Resultado> getListaResultados() {
        return listaResultados;
    }

    /**
     * Devuelve únicamente los resultados generados por un investigador
     * específico (para la pestaña "Resultados" de su sesión).
     */
    public ArrayList<Resultado> getResultadosPorInvestigador(String codigoInvestigador) {
        ArrayList<Resultado> resultado = new ArrayList<>();
        for (Resultado r : listaResultados) {
            if (codigoInvestigador.equalsIgnoreCase(r.getCodigoInvestigador())) {
                resultado.add(r);
            }
        }
        return resultado;
    }
}
