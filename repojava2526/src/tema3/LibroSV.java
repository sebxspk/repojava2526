package tema3;

public class LibroSV {

	public static void main(String[] args) {
	
		 // La clase Libro representa un libro con título, autor y número de páginas.
		 //Permite realizar acciones como leer páginas y verificar si el libro ha sido terminado.


		    private String título;
		    private String autor;
		    private int paginasTotales;
		    private int paginasLeidas;
		    
		   
		     //Constructor para crear un nuevo libro.
		  
		    public LibroSV(String título, String autor, int paginasTotales) {
		        this.título = título;
		        this.autor = autor;
		        this.paginasTotales = paginasTotales;
		        this.paginasLeidas = 0;
		    }
		    
		  
		     // Permite leer un número de páginas del libro.
		     // Si se excede el total de páginas, se ajusta al máximo permitido.
		    
		    public void leer(int paginas) {
		        int paginasPorLeer = paginasTotales - paginasLeidas;
		        int paginasALeer = Math.min(paginas, paginasPorLeer);
		        
		        if (paginasALeer > 0) {
		            paginasLeidas += paginasALeer;
		            System.out.println("Has leído " + paginasALeer + " páginas de '" + título + "'");
		        }
		        
		        if (paginasLeidas >= paginasTotales) {
		            System.out.println("¡Felicidades! Has terminado de leer '" + título + "'");
		        }
		    }
		    
		    /**
		     * Verifica si el libro ha sido completamente leído.
		     * 
		     * @return true si todas las páginas han sido leídas, false en caso contrario
		     */
		    public boolean estaTerminado() {
		        return paginasLeidas >= paginasTotales;
		    }
		    
		    /**
		     * Muestra la información del libro por consola.
		     */
		    public void mostrarInformacion() {
		        System.out.println("=== INFORMACIÓN DEL LIBRO ===");
		        System.out.println("Título: " + título);
		        System.out.println("Autor: " + autor);
		        System.out.println("Páginas totales: " + paginasTotales);
		        System.out.println("Páginas leídas: " + paginasLeidas);
		        System.out.println("Porcentaje leído: " + getPorcentajeLeido() + "%");
		        System.out.println("¿Terminado?: " + (estaTerminado() ? "Sí" : "No"));
		        System.out.println("=============================");
		    }
		    
		    /**
		     * Obtiene el título del libro.
		     * 
		     * @return El título del libro
		     */
		    public String getTítulo() {
		        return título;
		    }
		    
		    /**
		     * Obtiene el autor del libro.
		     * 
		     * @return El autor del libro
		     */
		    public String getAutor() {
		        return autor;
		    }
		    
		    /**
		     * Obtiene el número total de páginas del libro.
		     * 
		     * @return El número total de páginas
		     */
		    public int getPaginasTotales() {
		        return paginasTotales;
		    }
		    
		    /**
		     * Obtiene el número de páginas que han sido leídas.
		     * 
		     * @return El número de páginas leídas
		     */
		    public int getPaginasLeidas() {
		        return paginasLeidas;
		    }
		    
		    /**
		     * Calcula el porcentaje del libro que ha sido leído.
		     * 
		     * @return El porcentaje leído (0-100)
		     */
		    public double getPorcentajeLeido() {
		        if (paginasTotales == 0) return 0;
		        return (double) paginasLeidas / paginasTotales * 100;
		    }
		    
		    @Override
		    public String toString() {
		        return "Libro: '" + título + "' por " + autor + " (" + paginasLeidas + "/" + paginasTotales + " páginas)";
		    }
		}

	}

}
}
