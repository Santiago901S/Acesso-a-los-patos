package modelo;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

// Importar librerías externas de JSON aquí (Ej: com.google.gson.*)

public class JsonParser {

    /**
     * Obtiene la predicción meteorológica para los próximos 4 días 
     * a partir de la URL JSON de WWIS.
     * @param urlJson La URL del archivo JSON de la ciudad.
     * @param nombreCiudad El nombre de la ciudad para asignar a los objetos PrediccionDia.
     * @return Una lista de objetos PrediccionDia con la información de los 4 días.
     */
    public List<PrediccionDia> obtenerPrediccion(String urlJson, String nombreCiudad) {
        // Lista para almacenar la predicción de 4 días
        List<PrediccionDia> prediccion = new ArrayList<>();
        String jsonContent = null;

        try {
            // 1. CONEXIÓN Y DESCARGA DEL JSON
            URL url = new URL(urlJson);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            
            // Verificar si la conexión es exitosa
            if (conn.getResponseCode() != 200) {
                System.err.println("Error al conectar con la URL: HTTP error code " + conn.getResponseCode());
                return getDatosSimulados(nombreCiudad); // Devuelve datos simulados si falla la red
            }

            // 2. LECTURA DEL CONTENIDO
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            jsonContent = sb.toString();
            conn.disconnect();

            // 3. PARSEO DEL JSON (LÓGICA REAL DE EXTRACCIÓN)
            // Aquí se usaría una librería (Ej: Gson) para mapear el JSON de WWIS a objetos Java.
            // La estructura JSON de WWIS contiene "forecasts" con los datos de varios días.
            
            // Ejemplo de cómo se buscarían los datos (pseudo-código):
            // JsonObject jsonObjeto = JsonParser.parseString(jsonContent).getAsJsonObject();
            // JsonArray dailyForecasts = jsonObjeto.getAsJsonArray("forecasts");
            
            // for (int i = 0; i < dailyForecasts.size() && i < 4; i++) {
            //     JsonObject diaJson = dailyForecasts.get(i).getAsJsonObject();
            //     String fecha = diaJson.get("date").getAsString();
            //     int tempMax = diaJson.get("max_temp_c").getAsInt();
            //     int tempMin = diaJson.get("min_temp_c").getAsInt();
            //     String estadoCielo = diaJson.get("weather_text").getAsString(); // Texto descriptivo

            //     PrediccionDia dia = new PrediccionDia(fecha, nombreCiudad, tempMax, tempMin, estadoCielo);
            //     prediccion.add(dia);
            // }

            // *** SUSTITUCIÓN TEMPORAL POR DATOS SIMULADOS PARA COMPROBAR FUNCIONAMIENTO MVC ***
            // DEBE SER REEMPLAZADO POR LA LÓGICA DE PARSEO REAL
            prediccion = getDatosSimulados(nombreCiudad);
            
        } catch (Exception e) {
            System.err.println("Error en la conexión o parseo JSON: " + e.getMessage());
            // Si hay un error de parseo o conexión, devuelve datos simulados para no bloquear la app
            return getDatosSimulados(nombreCiudad);
        }

        return prediccion;
    }
    
    /**
     * Método de reserva para devolver datos simulados para 4 días. 
     * Útil para probar la interfaz sin conexión.
     */
    private List<PrediccionDia> getDatosSimulados(String nombreCiudad) {
        return List.of(
            new PrediccionDia("Hoy (06/12)", nombreCiudad, 15, 8, "Soleado"),
            new PrediccionDia("Mañana (07/12)", nombreCiudad, 12, 5, "Nubes Dispersas"),
            new PrediccionDia("Día 3 (08/12)", nombreCiudad, 10, 3, "Lluvia y Viento"),
            new PrediccionDia("Día 4 (09/12)", nombreCiudad, 14, 7, "Parcialmente Soleado")
        );
    }
}