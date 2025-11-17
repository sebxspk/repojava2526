package tema3;
import java.util.ArrayList;
public class Auto2 {
	    private String marca;
	    private String modelo;
	    private double precio;
	    private int anio;

	    public Auto2(String marca, String modelo, double precio, int anio) {
	        this.marca = marca;
	        this.modelo = modelo;
	        this.precio = precio;
	        this.anio = anio;
	    }

	    public String getMarca() {
	        return marca;
	    }

	    public void setMarca(String marca) {
	        this.marca = marca;
	    }
	    

	    public String getModelo() {
	        return modelo;
	    }

	    public void setModelo(String modelo) {
	        this.modelo = modelo;
	    }

	    public double getPrecio() {
	        return precio;
	    }

	    public void setPrecio(double precio) {
	        this.precio = precio;
	    }

	    public int getAnio() {
	        return anio;
	    }

	    public void setAnio(int anio) {
	        this.anio = anio;
	    }

	    public void mostrarInfo() {
	        System.out.println(marca + " " + modelo + " (" + anio + ") - $" + precio);
	    }

	    public boolean esCaro() {
	        return precio > 20000;
	    }
	}


