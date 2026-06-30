package Vista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class HistorialResultados extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    public HistorialResultados() {

        setTitle("Historial de Resultados");
        setSize(850,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        modelo = new DefaultTableModel();

        modelo.addColumn("No.");
        modelo.addColumn("Muestra");
        modelo.addColumn("Patrón");
        modelo.addColumn("Fecha");
        modelo.addColumn("Hora");
        modelo.addColumn("Resultado");
        modelo.addColumn("Investigador");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        JButton cerrar = new JButton("Cerrar");

        cerrar.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.add(cerrar);

        add(scroll,BorderLayout.CENTER);
        add(panelBoton,BorderLayout.SOUTH);

        cargarDatosEjemplo();
    }

    private void cargarDatosEjemplo(){

        modelo.addRow(new Object[]{
            1,
            "MS-001",
            "PQ-01",
            "30/06/2026",
            "09:10",
            "POSITIVO",
            "INV-001"
        });

        modelo.addRow(new Object[]{
            2,
            "MS-002",
            "PQ-03",
            "30/06/2026",
            "09:25",
            "NEGATIVO",
            "INV-002"
        });

        modelo.addRow(new Object[]{
            3,
            "MS-003",
            "PQ-05",
            "30/06/2026",
            "10:00",
            "POSITIVO",
            "INV-001"
        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new HistorialResultados().setVisible(true);

        });

    }

}