package Vista;

import Controlador.ControladorMuestras;
import Controlador.ControladorPatrones;
import Controlador.ControladorResultados;


public class PanelInvestigador extends javax.swing.JFrame {

    private final String codigoInvestigador;
    private final ControladorMuestras controladorMuestra;
    private final ControladorPatrones controladorPatrones;
    private final ControladorResultados controladorResultados;

    private AnalisisExperimentos panelAnalisis;
    private HistorialResultados panelResultados;

    public PanelInvestigador(String codigoInvestigador,
                             ControladorMuestras controladorMuestra,
                             ControladorPatrones controladorPatrones,
                             ControladorResultados controladorResultados) {
        this.codigoInvestigador = codigoInvestigador;
        this.controladorMuestra = controladorMuestra;
        this.controladorPatrones = controladorPatrones;
        this.controladorResultados = controladorResultados;
        initComponents();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {
        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Investigación - IPC Quimik (" + codigoInvestigador + ")");

        javax.swing.JPanel panelSuperior = new javax.swing.JPanel(new java.awt.BorderLayout());

        javax.swing.JLabel lblInvestigador = new javax.swing.JLabel("Investigador " + codigoInvestigador);
        lblInvestigador.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));

        javax.swing.JButton btnCerrarSesion = new javax.swing.JButton("Cerrar sesión");
        btnCerrarSesion.addActionListener(this::btnCerrarSesionActionPerformed);

        panelSuperior.add(lblInvestigador, java.awt.BorderLayout.WEST);
        panelSuperior.add(btnCerrarSesion, java.awt.BorderLayout.EAST);

        javax.swing.JTabbedPane tabs = new javax.swing.JTabbedPane();

        panelAnalisis = new AnalisisExperimentos(
                codigoInvestigador,
                controladorMuestra,
                controladorPatrones,
                controladorResultados
        );

        panelResultados = new HistorialResultados();

        tabs.addTab("Análisis", panelAnalisis);
        tabs.addTab("Resultados", panelResultados);

        setLayout(new java.awt.BorderLayout());
        add(panelSuperior, java.awt.BorderLayout.NORTH);
        add(tabs, java.awt.BorderLayout.CENTER);

        setSize(650, 500);
        setLocationRelativeTo(null);
    }

   private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {
    this.dispose();
}
}