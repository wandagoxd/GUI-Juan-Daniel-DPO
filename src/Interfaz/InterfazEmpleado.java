package Interfaz;

import javax.swing.JFrame;
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;	
public class InterfazEmpleado extends JFrame {

	public InterfazEmpleado() {
        // Configuración de la ventana principal
        setTitle("Sistema de un empleado");
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // 1. BANNER SUPERIOR
        JLabel lblBanner = new JLabel(new ImageIcon("Fotos/banner.png"));
        lblBanner.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblBanner, BorderLayout.NORTH);

        // PANEL CENTRAL CONTENEDOR
        JPanel panelCentral = new JPanel();
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));

        // 2. SECCIÓN: DATOS
        JPanel panelDatos = new JPanel(new BorderLayout(10, 10));
        panelDatos.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Datos", TitledBorder.LEFT, TitledBorder.TOP));

        // Formulario Izquierdo
        JPanel panelFormulario = new JPanel(new GridLayout(7, 2, 5, 5));
        panelFormulario.add(new JLabel("Nombre:"));
        panelFormulario.add(new JTextField("Pedro"));
        panelFormulario.add(new JLabel("Apellido:"));
        panelFormulario.add(new JTextField("Matallana"));
        panelFormulario.add(new JLabel("Género:"));
        panelFormulario.add(new JTextField("masculino"));
        panelFormulario.add(new JLabel("Fecha de nacimiento:"));
        panelFormulario.add(new JTextField("16-1-1982"));
        panelFormulario.add(new JLabel("Fecha de ingreso:"));
        panelFormulario.add(new JTextField("5-4-2000"));
        panelFormulario.add(new JLabel("Salario:"));
        panelFormulario.add(new JTextField("$1,500,000"));
        
        // Botón Modificar Salario (ocupa las dos columnas de la última fila)
        JButton btnModificar = new JButton("Modificar salario");
        panelFormulario.add(new JLabel("")); // Espacio vacío
        panelFormulario.add(btnModificar);

        // Imagen de Perfil Derecha
        JLabel lblPerfil = new JLabel(new ImageIcon("Fotos/perfil_hombre.png"));
        lblPerfil.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));

        panelDatos.add(panelFormulario, BorderLayout.CENTER);
        panelDatos.add(lblPerfil, BorderLayout.EAST);
        panelCentral.add(panelDatos);

        // 3. SECCIÓN: CÁLCULOS
        JPanel panelCalculos = new JPanel(new GridLayout(3, 2, 10, 5));
        panelCalculos.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Cálculos", TitledBorder.LEFT, TitledBorder.TOP));
        
        panelCalculos.add(new JButton("calcule edad"));
        panelCalculos.add(new JTextField());
        panelCalculos.add(new JButton("calcule antiguedad"));
        panelCalculos.add(new JTextField());
        panelCalculos.add(new JButton("calcule prestaciones"));
        panelCalculos.add(new JTextField());
        
        panelCentral.add(panelCalculos);
        add(panelCentral, BorderLayout.CENTER);

        // panel de botones
        JPanel panelOpciones = new JPanel(new GridLayout(1, 3, 5, 5));
        panelOpciones.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "Opciones", TitledBorder.LEFT, TitledBorder.TOP));
        
        panelOpciones.add(new JButton("Cambiar empleado"));
        panelOpciones.add(new JButton("Opción 1"));
        panelOpciones.add(new JButton("Opción 2"));
        
        add(panelOpciones, BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        // Ejecución de la interfaz en swing
        SwingUtilities.invokeLater(() -> {
            new InterfazEmpleado().setVisible(true);
        });
    }
}