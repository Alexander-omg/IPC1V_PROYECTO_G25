package vista;

import modelo.Investigador;
import modelo.Muestra;
import modelo.SistemaData;
import javax.swing.*;
import java.awt.*;

public class PanelAsignacion extends JPanel {
    private JComboBox<String> cbInvestigadores;
    private JComboBox<String> cbMuestras;
    private JButton btnAsignar;

    public PanelAsignacion() {
        setLayout(new GridBagLayout());
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        cbInvestigadores = new JComboBox<>();
        cbMuestras = new JComboBox<>();
        btnAsignar = new JButton("Asignar Muestra");

        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Investigador disponible:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; add(cbInvestigadores, gbc);
        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("Muestra (Estado 'Ingreso'):"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; add(cbMuestras, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        gbc.fill = GridBagConstraints.NONE; gbc.anchor = GridBagConstraints.CENTER;
        add(btnAsignar, gbc);

        btnAsignar.addActionListener(e -> efectuarAsignacion());
        actualizarCombos();
    }

    public void actualizarCombos() {
        cbInvestigadores.removeAllItems();
        cbMuestras.removeAllItems();

        for (Investigador inv : SistemaData.investigadores) {
            cbInvestigadores.addItem(inv.getCodigo() + " - " + inv.getNombre());
        }
        for (Muestra m : SistemaData.muestras) {
            if (m.getEstado().equalsIgnoreCase("Ingreso")) {
                cbMuestras.addItem(m.getCodigo() + " - " + m.getDescripcion());
            }
        }
    }

    private void efectuarAsignacion() {
        if (cbInvestigadores.getSelectedItem() == null || cbMuestras.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Faltan elementos por asignar.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String codInv = ((String) cbInvestigadores.getSelectedItem()).split(" - ")[0];
        String codMue = ((String) cbMuestras.getSelectedItem()).split(" - ")[0];

        Investigador objetivo = null;
        for (Investigador inv : SistemaData.investigadores) {
            if (inv.getCodigo().equals(codInv)) {
                objetivo = inv;
                break;
            }
        }

        for (Muestra m : SistemaData.muestras) {
            if (m.getCodigo().equals(codMue)) {
                m.setInvestigadorAsignado(objetivo);
                m.setEstado("En proceso"); // Cambio de estado reglamentario
                JOptionPane.showMessageDialog(this, "Experimento asignado. Estado actualizado a 'En proceso'.");
                break;
            }
        }
        actualizarCombos();
    }
}
