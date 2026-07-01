package vista;

import controlador.PatronController;
import modelo.Patron;
import modelo.SistemaData;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.File;

public class PanelPatrones extends JPanel {
    private JTable tablaPatrones;
    private DefaultTableModel modeloTabla;
    private JButton btnCrear, btnCargar, btnEliminar, btnVer;

    public PanelPatrones() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columnas = {"Código", "Nombre", "Dimensiones"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        tablaPatrones = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaPatrones);
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 10, 10));
        btnCrear = new JButton("Crear");
        btnCargar = new JButton("Cargar CSV");
        btnVer = new JButton("Ver HTML");
        btnEliminar = new JButton("Eliminar");

        panelBotones.add(btnCrear);
        panelBotones.add(btnCargar);
        panelBotones.add(btnVer);
        panelBotones.add(btnEliminar);

        JPanel panelDerecho = new JPanel(new BorderLayout());
        panelDerecho.add(panelBotones, BorderLayout.NORTH);
        add(panelDerecho, BorderLayout.EAST);

        btnCrear.addActionListener(e -> mostrarFormularioCrear());
        btnCargar.addActionListener(e -> ejecutarCargaMasiva());
        btnVer.addActionListener(e -> ejecutarVerHTML());
        btnEliminar.addActionListener(e -> ejecutarEliminacion());
        
        actualizarTabla();
    }

    public void actualizarTabla() {
        modeloTabla.setRowCount(0);
        for (Patron p : SistemaData.patrones) {
            int dim = p.getMatriz().length;
            modeloTabla.addRow(new Object[]{p.getCodigo(), p.getNombre(), dim + "x" + dim});
        }
    }

    private void mostrarFormularioCrear() {
        JTextField txtCodigo = new JTextField();
        JTextField txtNombre = new JTextField();
        JTextField txtPatron = new JTextField();
        Object[] fields = {
            "Código único del Patrón:", txtCodigo,
            "Nombre común:", txtNombre,
            "Matriz plana (separada por ;):", txtPatron
        };

        int option = JOptionPane.showConfirmDialog(this, fields, "Crear Nuevo Patrón", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            String codigo = txtCodigo.getText().trim();
            String nombre = txtNombre.getText().trim();
            String patronStr = txtPatron.getText().trim();

            if (codigo.isEmpty() || nombre.isEmpty() || patronStr.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            try {
                if (PatronController.agregarPatron(codigo, nombre, patronStr)) {
                    JOptionPane.showMessageDialog(this, "Patrón creado con éxito.");
                    actualizarTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "El código ingresado ya existe.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Formato erróneo. Verifique que sea una matriz cuadrada.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void ejecutarCargaMasiva() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            int cargados = PatronController.cargarPatronesCSV(chooser.getSelectedFile());
            JOptionPane.showMessageDialog(this, "Se importaron " + cargados + " registros desde el CSV.");
            actualizarTabla();
        }
    }

    private void ejecutarVerHTML() {
        int fila = tablaPatrones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Por favor seleccione una fila primero.");
            return;
        }
        String codigo = (String) modeloTabla.getValueAt(fila, 0);
        for (Patron p : SistemaData.patrones) {
            if (p.getCodigo().equals(codigo)) {
                PatronController.generarHTML(p);
                JOptionPane.showMessageDialog(this, "Se ha generado con éxito el archivo: Patron_" + codigo + ".html");
                break;
            }
        }
    }

    private void ejecutarEliminacion() {
        int fila = tablaPatrones.getSelectedRow();
        String codigo = (fila == -1) ? JOptionPane.showInputDialog(this, "Código a eliminar:") : (String) modeloTabla.getValueAt(fila, 0);
        
        if (codigo != null && !codigo.trim().isEmpty()) {
            if (PatronController.eliminarPatron(codigo.trim())) {
                JOptionPane.showMessageDialog(this, "Patrón removido.");
                actualizarTabla();
            } else {
                JOptionPane.showMessageDialog(this, "Patrón no encontrado.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}