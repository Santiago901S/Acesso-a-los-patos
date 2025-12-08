package controlador;

import modelo.PropertiesManager;
import modelo.JsonParser;
import modelo.PrediccionDia;
import vista.VentanaPrincipal;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;

public class ControladorMeteo {
    private VentanaPrincipal vista;
    private PropertiesManager modelProps;
    private JsonParser modelJson;
    private List<PrediccionDia> prediccionActual;

    public ControladorMeteo(VentanaPrincipal vista, PropertiesManager modelProps, JsonParser modelJson) {
        this.vista = vista;
        this.modelProps = modelProps;
        this.modelJson = modelJson; 
        
        // Conectar los eventos de la vista con los métodos del controlador
        this.vista.addSeleccionCiudadListener(new SeleccionCiudadListener());
        this.vista.addAnadirCiudadListener(new AnadirCiudadListener());
        this.vista.addSeleccionDiaListener(new SeleccionDiaListener());
    }
    
    /**
     * Lógica para cargar y mostrar la predicción de la ciudad seleccionada.
     */
 // Lógica dentro de SeleccionCiudadListener

    class SeleccionCiudadListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String ciudadSeleccionada = (String) vista.getCmbCiudades().getSelectedItem();
            if (ciudadSeleccionada != null) {
                String url = modelProps.getUrl(ciudadSeleccionada);
                
                // === MODIFICACIÓN CLAVE: Llamar al JsonParser real ===
                // 1. Obtener los 4 días de predicción
                prediccionActual = modelJson.obtenerPrediccion(url, ciudadSeleccionada); 
                
                // Verificar si hay datos
                if (prediccionActual != null && !prediccionActual.isEmpty()) {
                    // 2. Actualizar la vista para mostrar el primer día y poblar el selector
                    // (Se asume que tienes métodos en VentanaPrincipal para manejar esto)
                    vista.poblarDias(prediccionActual.stream().map(PrediccionDia::getFecha).toList());
                    vista.actualizarDatos(ciudadSeleccionada, prediccionActual.get(0));
                } else {
                     JOptionPane.showMessageDialog(vista, "No se pudieron obtener datos para " + ciudadSeleccionada, "Error de Datos", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }

    /**
     * Lógica para cambiar la información al seleccionar un día diferente.
     */
 // Lógica dentro de SeleccionCiudadListener

 // Fragmento de MeteoController.java, dentro de SeleccionCiudadListener

    class SeleccionDiaListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            int indiceDia = vista.getCmbDias().getSelectedIndex(); // Obtener el índice del día
            String ciudadSeleccionada = (String) vista.getCmbCiudades().getSelectedItem();

            if (prediccionActual != null && indiceDia >= 0) {
                // Mostrar la información del día correspondiente 
                vista.actualizarDatos(ciudadSeleccionada, prediccionActual.get(indiceDia));
            }
        }
    }

    /**
     * Lógica para añadir una nueva ciudad al fichero de propiedades[cite: 16].
     */
    class AnadirCiudadListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String nombre = JOptionPane.showInputDialog(vista, "Ingrese el nombre de la nueva ciudad (e.g., Rodas):");
            if (nombre != null && !nombre.trim().isEmpty()) {
                String url = JOptionPane.showInputDialog(vista, "Ingrese la URL JSON de WWIS (e.g., http://...):");
                if (url != null && !url.trim().isEmpty()) {
                    modelProps.anadirCiudad(nombre.trim(), url.trim());
                    JOptionPane.showMessageDialog(vista, "Ciudad '" + nombre + "' añadida y guardada.");
                    // vista.repoblarCmbCiudades(modelProps.getCiudades()); // Refrescar la lista en la vista
                }
            }
        }
    }
}