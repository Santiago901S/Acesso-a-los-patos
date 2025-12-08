package modelo;

public class PrediccionDia {
    private String fecha;
    private String ciudad;
    private int tempMax;
    private int tempMin;
    private String estadoCielo; // Soleado, Tormentas, etc. 

    // Constructor, Getters y Setters...
    // Ejemplo de Constructor:
    public PrediccionDia(String fecha, String ciudad, int tempMax, int tempMin, String estadoCielo) {
        this.fecha = fecha;
        this.ciudad = ciudad;
        this.tempMax = tempMax;
        this.tempMin = tempMin;
        this.estadoCielo = estadoCielo;
    }

	public String getFecha() {
		return fecha;
	}

	public String getCiudad() {
		return ciudad;
	}

	public int getTempMax() {
		return tempMax;
	}

	public int getTempMin() {
		return tempMin;
	}

	public String getEstadoCielo() {
		return estadoCielo;
	}

    // Métodos Getter (Omitidos para brevedad)
    // ...
  
}