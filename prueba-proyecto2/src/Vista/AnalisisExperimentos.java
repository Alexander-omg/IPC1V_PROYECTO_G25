package Vista;

import Controlador.ControladorMuestras;
import Controlador.ControladorPatrones;
import Controlador.ControladorResultados;
import Modelo.Muestra;
import Modelo.Patron;
import Modelo.Resultado;
import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Pantalla de "Análisis de Experimentos" del módulo de investigador.
 *
 * Muestra únicamente las muestras asignadas al investigador (estado
 * "Ingreso") y permite elegir cualquiera de los patrones registrados
 * para comparar. Al presionar "Analizar" abre la VentanaAnimacion que
 * ejecuta la comparación con un hilo en tiempo real.
 *
 * Esta clase recibe el código del investigador y los controladores ya
 * existentes en el sistema (no crea listas nuevas), para que comparta
 * los datos reales con el resto de la aplicación.
 */
public class AnalisisExperimentos extends JPanel {

    private final String codigoInvestigador;
    private final ControladorMuestras controladorMuestras;
    private final ControladorPatrones controladorPatrones;
    private final ControladorResultados controladorResultados;

    private JComboBox<Muestra> comboMuestras;
    private JComboBox<Patron> comboPatrones;
    private JButton btnAnalizar;
    private JLabel lblResultado;

    public AnalisisExperimentos(String codigoInvestigador,
                                 ControladorMuestras controladorMuestras,
                                 ControladorPatrones controladorPatrones,
                                 ControladorResultados controladorResultados) {
        this.codigoInvestigador = codigoInvestigador;
        this.controladorMuestras = controladorMuestras;
        this.controladorPatrones = controladorPatrones;
        this.controladorResultados = controladorResultados;

        construirInterfaz();
        cargarMuestrasPendientes();
        cargarPatrones();
    }

    private void construirInterfaz() {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Análisis de Experimentos");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 20f));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        add(titulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        add(new JLabel("Muestra"), gbc);
        gbc.gridx = 1;
        comboMuestras = new JComboBox<>();
        add(comboMuestras, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        add(new JLabel("Patrón a analizar"), gbc);
        gbc.gridx = 1;
        comboPatrones = new JComboBox<>();
        add(comboPatrones, gbc);

        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        btnAnalizar = new JButton("Analizar");
        btnAnalizar.addActionListener(e -> analizar());
        add(btnAnalizar, gbc);

        gbc.gridy = 4;
        JPanel panelResultado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelResultado.add(new JLabel("Resultados:"));
        lblResultado = new JLabel("");
        panelResultado.add(lblResultado);
        add(panelResultado, gbc);
    }

    /**
     * Recarga el combo de muestras con únicamente las pendientes
     * (estado "Ingreso") asignadas a este investigador. Se llama al
     * construir la pantalla y después de cada análisis completado.
     */
    public void cargarMuestrasPendientes() {
        comboMuestras.removeAllItems();
        for (Muestra m : controladorMuestras.getMuestrasPendientesDeInvestigador(codigoInvestigador)) {
            comboMuestras.addItem(m);
        }
    }

    private void cargarPatrones() {
        comboPatrones.removeAllItems();
        for (Patron p : controladorPatrones.getListaPatrones()) {
            comboPatrones.addItem(p);
        }
    }

    private void analizar() {
        Muestra muestraSeleccionada = (Muestra) comboMuestras.getSelectedItem();
        Patron patronSeleccionado = (Patron) comboPatrones.getSelectedItem();

        if (muestraSeleccionada == null) {
            JOptionPane.showMessageDialog(this,
                "No hay muestras pendientes para analizar.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (patronSeleccionado == null) {
            JOptionPane.showMessageDialog(this,
                "Debe seleccionar un patrón para comparar.",
                "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        btnAnalizar.setEnabled(false);

        VentanaAnimacion ventana = new VentanaAnimacion(
            muestraSeleccionada.getPatron(), patronSeleccionado);

        ventana.setAnalisisListener(exito ->
            onAnalisisTerminado(muestraSeleccionada, patronSeleccionado, exito));

        ventana.setVisible(true);
        ventana.iniciarAnimacion();
    }

    /**
     * Se ejecuta cuando el hilo de animación termina. Actualiza el
     * estado de la muestra, registra el resultado en el historial y
     * refresca la vista principal.
     */
    private void onAnalisisTerminado(Muestra muestra, Patron patron, boolean exito) {
        muestra.setEstado("Procesado");

        SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm");
        Date ahora = new Date();

        Resultado resultado = new Resultado(
            controladorResultados.siguienteNumeroAnalisis(),
            muestra.getCodigo(),
            patron.getCodigo(),
            formatoFecha.format(ahora),
            formatoHora.format(ahora),
            exito ? "Éxito" : "Fallo",
            codigoInvestigador
        );
        controladorResultados.agregarResultado(resultado);

        String texto = exito
            ? "La muestra indica que los resultados coinciden con " + patron.getNombre()
            : "La muestra indica que no coincide con " + patron.getNombre();
        lblResultado.setText(texto);
        lblResultado.setForeground(exito ? new Color(0, 128, 0) : Color.RED);

        cargarMuestrasPendientes();
        btnAnalizar.setEnabled(true);
    }
}
