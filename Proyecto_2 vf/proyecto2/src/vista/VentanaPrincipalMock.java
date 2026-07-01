package vista;

import modelo.Investigador;
import modelo.Muestra;
import modelo.SistemaData;
import javax.swing.*;

public class VentanaPrincipalMock extends JFrame {
    private JTabbedPane pestañas;

    public VentanaPrincipalMock() {
        setTitle("Módulo Integrado Visual - Proyecto 2 IPC1");
        setSize(950, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        prepararEntornoPrueba();

        pestañas = new JTabbedPane();

        PanelPatrones panelPatrones = new PanelPatrones();
        PanelAsignacion panelAsignacion = new PanelAsignacion();
        
        Investigador invLogueado = SistemaData.investigadores.get(0);
        PanelInvestigador panelInvestigador = new PanelInvestigador(this, invLogueado);

        pestañas.addTab("CRUD Patrones (Admin)", panelPatrones);
        pestañas.addTab("Asignar Muestras (Admin)", panelAsignacion);
        pestañas.addTab("Ventana del Investigador (" + invLogueado.getNombre() + ")", panelInvestigador);

        pestañas.addChangeListener(e -> {
            panelPatrones.actualizarTabla();
            panelAsignacion.actualizarCombos();
            panelInvestigador.actualizarVistasInves();
        });

        add(pestañas);
    }

    private void prepararEntornoPrueba() {
        if (SistemaData.investigadores.isEmpty()) {
            SistemaData.investigadores.add(new Investigador("QI-01", "Luis Arcángel García", "M", "clave123"));
            SistemaData.investigadores.add(new Investigador("QI-02", "Ingeniero Auxiliar USAC", "M", "admin"));
        }
        if (SistemaData.muestras.isEmpty()) {
            SistemaData.muestras.add(new Muestra("MQ-77", "Fluido de Ensayo A", "1;4;6;8;6;8;9;3;5"));
            SistemaData.muestras.add(new Muestra("MQ-99", "Cepa Bacteriana B", "2;3;1;4;5;6;7;8;9"));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new VentanaPrincipalMock().setVisible(true);
        });
    }
}