package tema3.rfef;
import java.time.LocalDate;
public class EquipoFutbolTestSebV {

	public static void main(String[] args) {

		        EntrenadorSebV entrenador = new EntrenadorSebV("Carlo Ancelotti", 65, 30, 25);
		        PorteroSebV portero = new PorteroSebV("Thibaut Courtois", 32, 10, 15);

		        DefensaSebV central1 = new DefensaSebV("Antonio Rüdiger", 31, 12, 8);
		        DefensaSebV central2 = new DefensaSebV("David Alaba", 33, 14, 10);
		        DefensaSebV interiorIzq = new DefensaSebV("Ferland Mendy", 30, 10, 6);
		        DefensaSebV interiorDcha = new DefensaSebV("Dani Carvajal", 34, 13, 9);

		        CentrocampistaSebasV medio1 = new CentrocampistaSebasV("Luka Modric", 39, 22, 25);
		        CentrocampistaSebasV medio2 = new CentrocampistaSebasV("Toni Kroos", 35, 20, 24);
		        CentrocampistaSebasV medio3 = new CentrocampistaSebasV("Federico Valverde", 27, 8, 10);

		        DelanteroSebV extremoIzq = new DelanteroSebV("Vinícius Jr", 25, 7, 8);
		        DelanteroSebV extremoDcha = new DelanteroSebV("Rodrygo Goes", 24, 6, 7);
		        DelanteroSebV delanteroCentro = new DelanteroSebV("Kylian Mbappé", 27, 8, 20);

		        // Crear objeto EquipoFutbolSebV
		        EquipoFutbolSebV equipo = new EquipoFutbolSebV(
		                "Real Madrid",
		                "Madrid",
		                "Santiago Bernabéu",
		                LocalDate.of(1902, 3, 6),
		                entrenador,
		                portero,
		                central1,
		                central2,
		                interiorIzq,
		                interiorDcha,
		                medio1,
		                medio2,
		                medio3,
		                extremoIzq,
		                extremoDcha,
		                delanteroCentro,
		                95
		        );

		        // Mostrar información del equipo
		        System.out.println("=== INFORMACIÓN DEL EQUIPO ===");
		        System.out.println(equipo.toString());
		    }
		}
