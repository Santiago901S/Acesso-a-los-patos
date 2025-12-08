package modelo;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;
import java.util.Set;

public class PropertiesManager {
    private static final String FICHERO_CONFIG = "src/resources/config.properties";
    private Properties configuracion;

    public PropertiesManager() {
        this.configuracion = new Properties();
        try {
            // Cargar el archivo de propiedades [cite: 22]
            this.configuracion.load(new FileReader(FICHERO_CONFIG));
        } catch (IOException e) {
            System.err.println("Error al cargar el archivo de configuración: " + FICHERO_CONFIG);
            e.printStackTrace();
        }
    }

    /**
     * Obtiene la lista de nombres de las ciudades configuradas.
     * @return Set<String> con los nombres de las ciudades [cite: 23, 24]
     */
    public Set<String> getCiudades() {
        return configuracion.stringPropertyNames();
    }

    /**
     * Obtiene la URL JSON de una ciudad por su nombre.
     * @param nombreCiudad Nombre de la ciudad (clave)
     * @return La URL asociada (valor) [cite: 26]
     */
    public String getUrl(String nombreCiudad) {
        return configuracion.getProperty(nombreCiudad);
    }

    /**
     * Permite añadir una nueva ciudad con su URL y guardar el fichero[cite: 16].
     * @param nombreCiudad Nombre de la nueva ciudad
     * @param urlJson URL del fichero JSON
     */
    public void anadirCiudad(String nombreCiudad, String urlJson) {
        configuracion.setProperty(nombreCiudad, urlJson);
        try (FileWriter writer = new FileWriter(FICHERO_CONFIG)) {
            configuracion.store(writer, "Configuración de Ciudades WWIS");
        } catch (IOException e) {
            System.err.println("Error al guardar la nueva ciudad en el fichero.");
            e.printStackTrace();
        }
    }
}
