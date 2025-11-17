package tema3.rfef;

import java.time.LocalDate;

public class EquipoFutbolSebV {

    // Atributos de la clase
    private String nombreEquipo;
    private String ciudad;
    private String nombreCampo;
    private LocalDate fechaFundacion;
    private EntrenadorSebV entrenador;
    private PorteroSebV porteroTitular;
    private DefensaSebV central1;
    private DefensaSebV central2;
    private DefensaSebV interiorIzq;
    private DefensaSebV interiorDcha;
    private CentrocampistaSebasV centrocampista1;
    private CentrocampistaSebasV centrocampista2;
    private CentrocampistaSebasV centrocampista3;
    private DelanteroSebV extremoIzq;
    private DelanteroSebV extremoDcha;
    private DelanteroSebV delanteroCentro;
    private int puntos;

    // Constructor vacío
    public EquipoFutbolSebV() {
    }

    // Constructor completo
    public EquipoFutbolSebV(String nombreEquipo, String ciudad, String nombreCampo, LocalDate fechaFundacion,
                            EntrenadorSebV entrenador, PorteroSebV porteroTitular,
                            DefensaSebV central1, DefensaSebV central2, DefensaSebV interiorIzq, DefensaSebV interiorDcha,
                            CentrocampistaSebasV centrocampista1, CentrocampistaSebasV centrocampista2, CentrocampistaSebasV centrocampista3,
                            DelanteroSebV extremoIzq, DelanteroSebV extremoDcha, DelanteroSebV delanteroCentro,
                            int puntos) {

        this.nombreEquipo = nombreEquipo;
        this.ciudad = ciudad;
        this.nombreCampo = nombreCampo;
        this.fechaFundacion = fechaFundacion;
        this.entrenador = entrenador;
        this.porteroTitular = porteroTitular;
        this.central1 = central1;
        this.central2 = central2;
        this.interiorIzq = interiorIzq;
        this.interiorDcha = interiorDcha;
        this.centrocampista1 = centrocampista1;
        this.centrocampista2 = centrocampista2;
        this.centrocampista3 = centrocampista3;
        this.extremoIzq = extremoIzq;
        this.extremoDcha = extremoDcha;
        this.delanteroCentro = delanteroCentro;
        this.puntos = puntos;
    }

    // Getters y setters
    public DefensaSebV getCentral1() { return central1; }
    public DefensaSebV getCentral2() { return central2; }
    public DefensaSebV getInteriorDcha() { return interiorDcha; }
    public DefensaSebV getInteriorIzq() { return interiorIzq; }
    public CentrocampistaSebasV getCentrocampista1() { return centrocampista1; }
    public CentrocampistaSebasV getCentrocampista2() { return centrocampista2; }
    public CentrocampistaSebasV getCentrocampista3() { return centrocampista3; }
    public DelanteroSebV getDelanteroCentro() { return delanteroCentro; }
    public DelanteroSebV getExtremoDcha() { return extremoDcha; }
    public DelanteroSebV getExtremoIzq() { return extremoIzq; }
    public PorteroSebV getPorteroTitular() { return porteroTitular; }
    public EntrenadorSebV getEntrenador() { return entrenador; }
    public String getNombreEquipo() { return nombreEquipo; }
    public String getNombreCampo() { return nombreCampo; }
    public String getCiudad() { return ciudad; }
    public LocalDate getFechaFundacion() { return fechaFundacion; }
    public int getPuntos() { return puntos; }

    public void setCentral1(DefensaSebV central1) { this.central1 = central1; }
    public void setCentral2(DefensaSebV central2) { this.central2 = central2; }
    public void setInteriorDcha(DefensaSebV interiorDcha) { this.interiorDcha = interiorDcha; }
    public void setInteriorIzq(DefensaSebV interiorIzq) { this.interiorIzq = interiorIzq; }
    public void setCentrocampista1(CentrocampistaSebasV centrocampista1) { this.centrocampista1 = centrocampista1; }
    public void setCentrocampista2(CentrocampistaSebasV centrocampista2) { this.centrocampista2 = centrocampista2; }
    public void setCentrocampista3(CentrocampistaSebasV centrocampista3) { this.centrocampista3 = centrocampista3; }
    public void setDelanteroCentro(DelanteroSebV delanteroCentro) { this.delanteroCentro = delanteroCentro; }
    public void setExtremoDcha(DelanteroSebV extremoDcha) { this.extremoDcha = extremoDcha; }
    public void setExtremoIzq(DelanteroSebV extremoIzq) { this.extremoIzq = extremoIzq; }
    public void setPorteroTitular(PorteroSebV porteroTitular) { this.porteroTitular = porteroTitular; }
    public void setEntrenador(EntrenadorSebV entrenador) { this.entrenador = entrenador; }
    public void setNombreEquipo(String nombreEquipo) { this.nombreEquipo = nombreEquipo; }
    public void setNombreCampo(String nombreCampo) { this.nombreCampo = nombreCampo; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public void setFechaFundacion(LocalDate fechaFundacion) { this.fechaFundacion = fechaFundacion; }
    public void setPuntos(int puntos) { this.puntos = puntos; }

    // toString compacto
    @Override
    public String toString() {
        return "Equipo: " + nombreEquipo +
               "\nCiudad: " + ciudad +
               "\nCampo: " + nombreCampo +
               "\nFecha fundación: " + fechaFundacion +
               "\nPuntos: " + puntos +
               "\nEntrenador: " + (entrenador != null ? entrenador : "N/A") +
               "\nPortero: " + (porteroTitular != null ? porteroTitular : "N/A") +
               "\nDefensas: " + interiorIzq + ", " + central1 + ", " + central2 + ", " + interiorDcha +
               "\nCentrocampistas: " + centrocampista1 + ", " + centrocampista2 + ", " + centrocampista3 +
               "\nDelanteros: " + extremoIzq + ", " + delanteroCentro + ", " + extremoDcha;
    }
}
