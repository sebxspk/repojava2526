package tema3.rfef;
import java.util.Random;
public class Liga {

	    // Atributos
	    private EquipoFutbolSebV equipo1;
	    private EquipoFutbolSebV equipo2;
	    private EquipoFutbolSebV equipo3;
	    private EquipoFutbolSebV equipo4;

	    // Constructor
	    public Liga(EquipoFutbolSebV equipo1, EquipoFutbolSebV equipo2, EquipoFutbolSebV equipo3, EquipoFutbolSebV equipo4) {
	        this.equipo1 = equipo1;
	        this.equipo2 = equipo2;
	        this.equipo3 = equipo3;
	        this.equipo4 = equipo4;
	    }

	    // Getters
	    public EquipoFutbolSebV getEquipo1() { return equipo1; }
	    public EquipoFutbolSebV getEquipo2() { return equipo2; }
	    public EquipoFutbolSebV getEquipo3() { return equipo3; }
	    public EquipoFutbolSebV getEquipo4() { return equipo4; }

	    // Setters
	    public void setEquipo1(EquipoFutbolSebV equipo1) { this.equipo1 = equipo1; }
	    public void setEquipo2(EquipoFutbolSebV equipo2) { this.equipo2 = equipo2; }
	    public void setEquipo3(EquipoFutbolSebV equipo3) { this.equipo3 = equipo3; }
	    public void setEquipo4(EquipoFutbolSebV equipo4) { this.equipo4 = equipo4; }

	    // Simular un partido entre dos equipos
	    public void simularPartido(EquipoFutbolSebV equipoLocal, EquipoFutbolSebV equipoVisitante) {
	        Random rand = new Random();
	        int golesLocal = rand.nextInt(5);
	        int golesVisitante = rand.nextInt(5);
	        
	        DelanteroSebV pichichi = null; 
	        PorteroSebV zamora = null;

	        System.out.println("Partido: " + equipoLocal.getNombreEquipo() + " " + golesLocal +
	                " - " + golesVisitante + " " + equipoVisitante.getNombreEquipo());

	        if (golesLocal > golesVisitante) {
	            equipoLocal.setPuntos(equipoLocal.getPuntos() + 3);
	        } else if (golesLocal < golesVisitante) {
	            equipoVisitante.setPuntos(equipoVisitante.getPuntos() + 3);
	        } else {
	            equipoLocal.setPuntos(equipoLocal.getPuntos() + 1);
	            equipoVisitante.setPuntos(equipoVisitante.getPuntos() + 1);
	        }
	    }

	    // Listar puntos de todos los equipos
	    public void listarPuntos() {
	        System.out.println("=== PUNTOS DE LA LIGA ===");
	        System.out.println(equipo1.getNombreEquipo() + ": " + equipo1.getPuntos());
	        System.out.println(equipo2.getNombreEquipo() + ": " + equipo2.getPuntos());
	        System.out.println(equipo3.getNombreEquipo() + ": " + equipo3.getPuntos());
	        System.out.println(equipo4.getNombreEquipo() + ": " + equipo4.getPuntos());
	    }

	    // toString
	    @Override
	    public String toString() {
	        return "LigaSebV:\n" +
	                "1) " + equipo1.getNombreEquipo() + "\n" +
	                "2) " + equipo2.getNombreEquipo() + "\n" +
	                "3) " + equipo3.getNombreEquipo() + "\n" +
	                "4) " + equipo4.getNombreEquipo();
	    }
	}

