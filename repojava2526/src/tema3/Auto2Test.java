package tema3;

public class Auto2Test {

	public static void main(String[] args) {

		        Consecionaria cons = new Consecionaria("AutoMax");

		        Auto2 a1 = new Auto2("Toyota", "Corolla", 18000, 2015);
		        Auto2 a2 = new Auto2("BMW", "Serie 3", 35000, 2020);
		        Auto2 a3 = new Auto2("Ford", "Fiesta", 15000, 2018);

		        cons.agregarAuto(a1);
		        cons.agregarAuto(a2);
		        cons.agregarAuto(a3);

		        cons.mostrarAutos();
		        System.out.println();
		        cons.mostrarAutosCaros();
		    }
		}

