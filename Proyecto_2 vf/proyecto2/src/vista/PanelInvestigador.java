package vista;

import modelo.Investigador;
import modelo.Muestra;
import modelo.Patron;
import modelo.ResultadoAnalisis;
import modelo.SistemaData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelInvestigador extends JPanel {
    private Investigador investigadorLogueado;
    private JComboBox<String> cbMuestras;
    private JComboBox<String> cbPatrones;
    private JButton btnAnalizar;
    private JLabel lblInformativo;
    private JTable tablaResultados;
    private DefaultTableModel modeloHistorial;
    private JFrame framePadre;

    public PanelInvestigador(JFrame framePadre, Investigador investigador) {
        this.framePadre = framePadre;
        this.investigadorLogueado = investigador;
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Panel de Operaciones (Arriba)
        JPanel panelControl = new JPanel(new GridBagLayout());
        panelControl.setBorder(BorderFactory.createTitledBorder("Módulo de Diagnóstico Científico"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbMuestras = new JComboBox<>();
        cbPatrones = new JComboBox<>();
        btnAnalizar = new JButton("Iniciar Analizar");

        gbc.gridx = 0; gbc.gridy = 0; panelControl.add(new JLabel("Muestra asignada ('En proceso'):"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; panelControl.add(cbMuestras, gbc);
        gbc.gridx = 0; gbc.gridy = 1; panelControl.add(new JLabel("Patrón patógeno a contrastar:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; panelControl.add(cbPatrones, gbc);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.NONE;
        panelControl.add(btnAnalizar, gbc);

        lblInformativo = new JLabel("La muestra indica que: Esperando ejecución...", JLabel.CENTER);
        lblInformativo.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 12));
        gbc.gridy = 3; gbc.gridwidth = 2; gbc.fill = GridBagConstraints.HORIZONTAL;
        panelControl.add(lblInformativo, gbc);

        add(panelControl, BorderLayout.NORTH);

        // Tabla del Historial de Resultados (Abajo)
        JPanel panelHistorial = new JPanel(new BorderLayout());
        panelHistorial.setBorder(BorderFactory.createTitledBorder("Historial Personal de Resultados"));
        String[] cabecera = {"No. Análisis", "Muestra", "Patrón", "Fecha", "Hora", "Resultado"};
        modeloHistorial = new DefaultTableModel(cabecera, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaResultados = new JTable(modeloHistorial);
        panelHistorial.add(new JScrollPane(tablaResultados), BorderLayout.CENTER);
        add(panelHistorial, BorderLayout.CENTER);

        btnAnalizar.addActionListener(e -> dispararAnalisisConHilo());
        actualizarVistasInves();
    }

    public void actualizarVistasInves() {
        cbMuestras.removeAllItems();
        cbPatrones.removeAllItems();
        modeloHistorial.setRowCount(0);

        if (investigadorLogueado == null) return;

        // Cargar muestras asignadas pendientes
        for (Muestra m : SistemaData.muestras) {
            if (m.getInvestigadorAsignado() != null && 
                m.getInvestigadorAsignado().getCodigo().equals(investigadorLogueado.getCodigo()) &&
                m.getEstado().equalsIgnoreCase("En proceso")) {
                cbMuestras.addItem(m.getCodigo() + " - " + m.getDescripcion());
            }
        }
        // Cargar patrones de bacterias
        for (Patron p : SistemaData.patrones) {
            cbPatrones.addItem(p.getCodigo() + " - " + p.getNombre());
        }
        // Llenar tabla de historial propio
        for (ResultadoAnalisis ra : SistemaData.historial) {
            if (ra.getCodigoInvestigador().equals(investigadorLogueado.getCodigo())) {
                modeloHistorial.addRow(new Object[]{
                    ra.getNoAnalisis(), ra.getCodigoMuestra(), ra.getCodigoPatron(),
                    ra.getFecha(), ra.getHora(), ra.getResultado()
                });
            }
        }
    }

    private void dispararAnalisisConHilo() {
        if (cbMuestras.getSelectedItem() == null || cbPatrones.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar muestra y patrón.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String codMue = ((String) cbMuestras.getSelectedItem()).split(" - ")[0];
        String codPat = ((String) cbPatrones.getSelectedItem()).split(" - ")[0];

        Muestra mSel = null;
        for (Muestra m : SistemaData.muestras) {
            if (m.getCodigo().equals(codMue)) { mSel = m; break; }
        }
        Patron pSel = null;
        for (Patron p : SistemaData.patrones) {
            if (p.getCodigo().equals(codPat)) { pSel = p; break; }
        }

        if (mSel != null && pSel != null) {
            if (mSel.getMatrizM1().length != pSel.getMatriz().length) {
                JOptionPane.showMessageDialog(this, "Las dimensiones de las matrices no coinciden.", "Error de entrada", JOptionPane.ERROR_MESSAGE);
                return;
            }
            VentanaAnimacion pop = new VentanaAnimacion(framePadre, mSel, pSel, this);
            pop.setVisible(true);
        }
    }

    public void finalizacionDeHiloNotificacion(String veredicto) {
        lblInformativo.setText("La muestra indica que " + veredicto);
        actualizarVistasInves();
    }
}