package tema3.rfef;

public class PorteroSebV {

	private int edad;
	private String nombre;
	private int añosExperiencia;
	private int titulos;

	public PorteroSebV(String nombre, int edad, int añosExperiencia, int titulos) {
		this.edad = edad;
		this.nombre = nombre;
		this.añosExperiencia = añosExperiencia;
		this.titulos = titulos;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getAñosExperiencia() {
		return añosExperiencia;
	}

	public void setAñosExperiencia(int añosExperiencia) {
		this.añosExperiencia = añosExperiencia;
	}

	public int getTitulos() {
		return titulos;
	}

	public void setTitulos(int titulos) {
		this.titulos = titulos;
	}

	@Override
	public String toString() {
		return "Portero{name='" + nombre + "', edad=" + edad + ", añosExp=" + añosExperiencia + ", titulos=" + titulos
				+ "}";
	}

	public void recibirGol(int golesVisitante) {
		// TODO Auto-generated method stub
		
	}

	public int getGolesRecibidos() {
		// TODO Auto-generated method stub
		return 0;
		
	}

}
