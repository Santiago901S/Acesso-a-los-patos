package vista;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Set;

import javax.swing.*;
import modelo.PrediccionDia;

public class VentanaPrincipal extends JFrame {
    
    // Componentes de la Interfaz
    private JComboBox<String> cmbCiudades;
    private JComboBox<String> cmbDias; // Para seleccionar el día concreto [cite: 30]
    private JButton btnAnadirCiudad;
    private JLabel lblCiudadActual;
    private JLabel lblIconoClima; // Para la imagen visual [cite: 32]
    private JLabel lblTempMaxMin;
    
    public VentanaPrincipal(Set<String> ciudadesIniciales) {
        super("T2. Proyecto Meteo - Grecia");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 450);
        this.setLayout(new BorderLayout());

        // --- Panel Superior: Configuración y Selección ---
        JPanel panelConfig = new JPanel();
        panelConfig.setBackground(new Color(200, 220, 240)); 
        panelConfig.add(new JLabel("Ciudad:"));
        
        cmbCiudades = new JComboBox<>(ciudadesIniciales.toArray(new String[0]));
        panelConfig.add(cmbCiudades);

        btnAnadirCiudad = new JButton("➕ Añadir Ciudad");
        panelConfig.add(btnAnadirCiudad);
        
        this.add(panelConfig, BorderLayout.NORTH);
        
        // --- Panel Central: Información Meteorológica ---
        JPanel panelMeteo = new JPanel();
        panelMeteo.setLayout(new BoxLayout(panelMeteo, BoxLayout.Y_AXIS));
        
        // Indicador de País/Ciudad [cite: 28]
        lblCiudadActual = new JLabel("PAÍS: GRECIA | CIUDAD: Seleccione una");
        lblCiudadActual.setFont(new Font("Arial", Font.BOLD, 16));
        panelMeteo.add(lblCiudadActual);
        
        // Selector de Días [cite: 30]
        JPanel panelSelectorDia = new JPanel();
        panelSelectorDia.add(new JLabel("Predicción para el día:"));
        cmbDias = new JComboBox<>(); // Se poblará al seleccionar ciudad
        panelSelectorDia.add(cmbDias);
        panelMeteo.add(panelSelectorDia);
        
        // Icono y Datos (La parte visual) [cite: 32]
        lblIconoClima = new JLabel("

[Image of sun and clouds]
"); // Placeholder para la imagen [cite: 32]
        lblIconoClima.setFont(new Font("Arial", Font.PLAIN, 100)); // Simulación de icono grande
        panelMeteo.add(lblIconoClima);
        
        lblTempMaxMin = new JLabel("Temp: Max 0ºC / Min 0ºC | Estado: -");
        lblTempMaxMin.setFont(new Font("Arial", Font.PLAIN, 20));
        panelMeteo.add(lblTempMaxMin);

        this.add(panelMeteo, BorderLayout.CENTER);
        
        this.setVisible(true);
    }
    
    // --- Métodos públicos para que el Controlador interactúe ---

    public void addSeleccionCiudadListener(ActionListener listener) {
        cmbCiudades.addActionListener(listener);
    }

    public void addSeleccionDiaListener(ActionListener listener) {
        cmbDias.addActionListener(listener);
    }
    
    public void addAnadirCiudadListener(ActionListener listener) {
        btnAnadirCiudad.addActionListener(listener);
    }

    /**
     * Actualiza los datos de la interfaz con la predicción del día seleccionado.
     */
    public void actualizarDatos(String nombreCiudad, PrediccionDia dia) {
        lblCiudadActual.setText("PAÍS: GRECIA | CIUDAD: " + nombreCiudad);
        lblTempMaxMin.setText(String.format("Fecha: %s | Temp: Max %dºC / Min %dºC | Estado: %s",
                dia.getFecha(), dia.getTempMax(), dia.getTempMin(), dia.getEstadoCielo()));
        
        // Lógica para establecer la imagen visual (simulación con texto) [cite: 32]
        String icono = getIconoParaEstado(dia.getEstadoCielo());
        lblIconoClima.setText(icono);
        // Aquí se usaría new ImageIcon(ruta_imagen) para un resultado real
        
        this.revalidate();
        this.repaint();
    }

    /**
     * Simulación de mapeo para la parte visual[cite: 32].
     */
    private String getIconoParaEstado(String estado) {
        if (estado.contains("Soleado")) return "

[Image of a sun]
";
        if (estado.contains("Nubes")) return "

[Image of a cloud]
";
        if (estado.contains("Lluvia") || estado.contains("Tormenta")) return "

[Image of a storm cloud with lightning]
";
        return "

[Image of a simple cloud]
";
    }
 // Dentro de vista/VentanaPrincipal.java

 // ... otros métodos ...

 // Métodos agregados para solucionar los errores del Controlador:

 /**
  * Permite al controlador obtener el JComboBox de ciudades para leer el item seleccionado.
  */
 public JComboBox<String> getCmbCiudades() {
     return cmbCiudades;
 }

 /**
  * Permite al controlador obtener el JComboBox de días para leer el item seleccionado.
  */
 public JComboBox<String> getCmbDias() {
     return cmbDias;
 }

 /**
  * Rellena el selector de días de la predicción (los 4 días)
  * @param fechas Lista de strings (fechas o descripciones) para los 4 días.
  */
 public void poblarDias(List<String> fechas) {
     // Es importante eliminar elementos previos
     cmbDias.removeAllItems(); 
     for (String fecha : fechas) {
         cmbDias.addItem(fecha);
     }
     // Seleccionar el primer día por defecto si hay elementos
     if (!fechas.isEmpty()) {
         cmbDias.setSelectedIndex(0);
     }
 }
    
    // ... otros métodos para poblar el cmbDias ...
}
