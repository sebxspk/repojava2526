package tema3;
import java.util.ArrayList;

public class Consecionaria {
    private String nombre;
    private ArrayList<Auto2> autos;

    public Consecionaria(String nombre) {
        this.nombre = nombre;
        this.autos = new ArrayList<>();
    }

    public void agregarAuto(Auto2 a3) {
        autos.add(a3);
    }

    public void mostrarAutos() {
        System.out.println("Autos en " + nombre + ":");
        for (Auto2 a : autos) {
            a.mostrarInfo();
        }
    }

    public void mostrarAutosCaros() {
        System.out.println("Autos caros en " + nombre + ":");
        for (Auto2 a : autos) {
            if (a.esCaro()) {
                a.mostrarInfo();
            }
        }
    }
}
