package tema3.rfef;

import java.time.LocalDate;
import java.util.Random;
import java.util.Arrays;

public class LigaTestSV {

    public static void main(String[] args) {

        // --- CREAR 4 EQUIPOS CON JUGADORES CON VALORES A 0 ---
        EquipoFutbolSebV[] equipos = new EquipoFutbolSebV[4];

        for (int i = 0; i < 4; i++) {
            // Entrenador y portero
            EntrenadorSebV entrenador = new EntrenadorSebV("Entrenador" + (i+1), 0,0,0);
            PorteroSebV portero = new PorteroSebV("Portero" + (i+1), 0,0,0);

            // Defensas
            DefensaSebV central1 = new DefensaSebV("Central1-" + (i+1),0,0,0);
            DefensaSebV central2 = new DefensaSebV("Central2-" + (i+1),0,0,0);
            DefensaSebV interiorIzq = new DefensaSebV("InteriorIzq-" + (i+1),0,0,0);
            DefensaSebV interiorDcha = new DefensaSebV("InteriorDcha-" + (i+1),0,0,0);

            // Centrocampistas
            CentrocampistaSebasV medio1 = new CentrocampistaSebasV("Medio1-" + (i+1),0,0,0);
            CentrocampistaSebasV medio2 = new CentrocampistaSebasV("Medio2-" + (i+1),0,0,0);
            CentrocampistaSebasV medio3 = new CentrocampistaSebasV("Medio3-" + (i+1),0,0,0);

            // Delanteros
            DelanteroSebV extremoIzq = new DelanteroSebV("ExtIzq-" + (i+1),0,0,0);
            DelanteroSebV extremoDcha = new DelanteroSebV("ExtDcha-" + (i+1),0,0,0);
            DelanteroSebV delanteroCentro = new DelanteroSebV("DelCentro-" + (i+1),0,0,0);

            // Crear equipo
            equipos[i] = new EquipoFutbolSebV(
                    "Equipo" + (i+1),
                    "Ciudad" + (i+1),
                    "Campo" + (i+1),
                    LocalDate.now(),
                    entrenador,
                    portero,
                    central1, central2, interiorIzq, interiorDcha,
                    medio1, medio2, medio3,
                    extremoIzq, extremoDcha, delanteroCentro,
                    0
            );
        }

        // --- SIMULAR PARTIDOS ---
        Random rand = new Random();
        for (int k = 0; k < 5; k++) { // 5 partidos aleatorios
            int local = rand.nextInt(4);
            int visitante;
            do {
                visitante = rand.nextInt(4);
            } while (visitante == local);

            EquipoFutbolSebV eqLocal = equipos[local];
            EquipoFutbolSebV eqVisitante = equipos[visitante];

            int golesLocal = rand.nextInt(5);
            int golesVisitante = rand.nextInt(5);

            // Sumar puntos
            if (golesLocal > golesVisitante) eqLocal.setPuntos(eqLocal.getPuntos()+3);
            else if (golesVisitante > golesLocal) eqVisitante.setPuntos(eqVisitante.getPuntos()+3);
            else { eqLocal.setPuntos(eqLocal.getPuntos()+1); eqVisitante.setPuntos(eqVisitante.getPuntos()+1); }

            // Sumar goles a delanteros (simple, uno por gol)
            DelanteroSebV[] delLocal = {eqLocal.getDelanteroCentro(), eqLocal.getExtremoIzq(), eqLocal.getExtremoDcha()};
            DelanteroSebV[] delVisitante = {eqVisitante.getDelanteroCentro(), eqVisitante.getExtremoIzq(), eqVisitante.getExtremoDcha()};

            for (int i = 0; i < golesLocal; i++) delLocal[i % 3].sumarGol();
            for (int i = 0; i < golesVisitante; i++) delVisitante[i % 3].sumarGol();

            // Porteros reciben goles
            eqLocal.getPorteroTitular().recibirGol(golesVisitante);
            eqVisitante.getPorteroTitular().recibirGol(golesLocal);
        }

        // --- CLASIFICACIÓN ---
        Arrays.sort(equipos, (a,b) -> b.getPuntos() - a.getPuntos());
        System.out.println("=== Clasificación de la Liga ===");
        for (int i=0; i<4; i++) System.out.println((i+1) + ". " + equipos[i]);

        // --- PICHICHI ---
        DelanteroSebV pichichi = null;
        EquipoFutbolSebV eqPichichi = null;
        for (EquipoFutbolSebV e : equipos) {
            DelanteroSebV[] del = { e.getDelanteroCentro(), e.getExtremoIzq(), e.getExtremoDcha() };
            for (DelanteroSebV d : del) {
                if (pichichi==null || d.getGoles() > pichichi.getGoles()) {
                    pichichi = d;
                    eqPichichi = e;
                }
            }
        }
        System.out.println("\nPichichi: " + pichichi.getNombre() + " - Equipo: " + eqPichichi.getNombreEquipo() + " - Goles: " + pichichi.getGoles());

        // --- ZAMORA ---
        PorteroSebV zamora = null;
        EquipoFutbolSebV eqZamora = null;
        for (EquipoFutbolSebV e : equipos) {
            PorteroSebV p = e.getPorteroTitular();
            if (zamora == null || p.getGolesRecibidos() < zamora.getGolesRecibidos()) {
                zamora = p;
                eqZamora = e;
            }
        }
        System.out.println("Zamora: " + zamora.getNombre() + " - Equipo: " + eqZamora.getNombreEquipo() + " - Goles recibidos: " + zamora.getGolesRecibidos());
    }
}
