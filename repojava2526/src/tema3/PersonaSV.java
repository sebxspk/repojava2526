package tema3;

public class PersonaSV {

	public static void main(String[] args) {
		
		String nombre;
		int edad;
		boolean saludar;
		double Estatura;
	
		public PersonaSV(String nombre, int edad, double Estatura)  {
			this.nombre = nombre;
			this.edad = edad;
			this.Estatura = Estatura; 		
			//metodos

			}
			//Nombre
		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		} 
		
			//Edad
		public int getEdad() {
			return edad;
		}

		public void setEdad(int edad) {
			this.edad = edad;
		}
		
			//Estatura
		public double getEstatura() {
			return Estatura;
		}

		public void setEstatura(double estatura) {
			Estatura = estatura;
		}
			//saludar
		public boolean isSaludar() {
			return saludar;
		}
		public void setSaludar(boolean saludar) {
			this.saludar = saludar;
		}
	
		public void cumplirAnyos(int cumplirAnyos) {
		}
		
		public String toString() {
			return "nombre "+nombre+" edad "+edad+" estatura "+Estatura;

		}

	}

}