package tema3;

public class CarameloTest {

	public static void main(String[] args) {

		//----Guarda informacion de cada caramelo con la estructura que hay en la clase "Caramelos"
		
		Caramelos caramelos1 = new Caramelos("Bombombun", 2026, 3);
		Caramelos caramelos2 = new Caramelos("Chupetin", 2023, 1);
		
		
		//----Funciones para indicar la accion que indica si estan vencidos o no
		
		caramelos1.infCaramelos();
		System.out.print("\nEsta vencido? " + caramelos1.estaVencido()+"\n");
		
		caramelos2.infCaramelos();
		System.out.print("\nEsta vencido? " + caramelos2.estaVencido()+"\n");
		
	}

}
