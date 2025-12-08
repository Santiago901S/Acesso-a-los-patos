package principal;

import java.util.Set;

import controlador.ControladorMeteo;
import modelo.JsonParser;
import modelo.PropertiesManager;
import vista.VentanaPrincipal;

public class AppPrincipal {
    public static void main(String[] args) {
        
        // 1. Instanciar el Modelo (Gestores de Datos)
        PropertiesManager modelProps = new PropertiesManager();
        JsonParser modelJson = new JsonParser(); // Necesita implementación
        
        // 2. Obtener los datos iniciales para la Vista
        Set<String> ciudadesIniciales = modelProps.getCiudades();
        
        // 3. Instanciar la Vista
        VentanaPrincipal vista = new VentanaPrincipal(ciudadesIniciales);
        
        // 4. Instanciar el Controlador, uniéndolo todo
        ControladorMeteo controlador = new ControladorMeteo(vista, modelProps, modelJson);
    }
}
