package tema3;

public class AutoTest {

	public static void main(String[] args) {
	
		        Auto auto1 = new Auto("Toyota", "Corolla", 2005);
		        Auto auto2 = new Auto("Ford", "Focus", 2018);

		        auto1.mostrarInfo();
		        System.out.println("¿Es antiguo? " + auto1.esAntiguo());

		        auto2.mostrarInfo();
		        System.out.println("¿Es antiguo? " + auto2.esAntiguo());
		    }
		

	}

