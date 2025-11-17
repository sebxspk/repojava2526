package tema3;

public class Auto {

	    String marca;
	    String modelo;
	    int anio;

	    public Auto(String marca, String modelo, int anio) {
	        this.marca = marca;
	        this.modelo = modelo;
	        this.anio = anio;
	    }

	    public void mostrarInfo() {
	        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + anio);
	    }

	    public boolean esAntiguo() {
	        return anio < 2010;
	    }
	}

