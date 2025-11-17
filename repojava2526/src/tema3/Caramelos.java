package tema3;

public class Caramelos {

	//-----atributos
	
	String marca;
	int aniodevenc;
	int numCaramelos;
	int anio = 2025;
	
	//------constructor
	
	public Caramelos(String marca, int aniodevenc, int numCaramelos) {
		this.aniodevenc = aniodevenc;
		this.marca = marca;
		this.numCaramelos = numCaramelos;
		
	//------Metodos
		
		
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public int getAniodevenc() {
		return aniodevenc;
	}

	public void setAniodevenc(int aniodevenc) {
		this.aniodevenc = aniodevenc;
	}
	
	public void infCaramelos() {
		System.out.print("Marca: "+marca+", Año de vencimiento: "+aniodevenc+", numCaramelos: "+numCaramelos); 
	}
	
	public boolean estaVencido() {
		return aniodevenc < 2025;
	}
		
	
}
	
