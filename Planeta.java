package Locations;

import GameMap.Evento;
/**
 * Clase que representa un Planeta, con su nombre, elemento principal, categoría y distancia al sol.
 * @author Noelia Sánchez
 * @version 1.0
 * @see Evento
 */

public class Planeta {
    private String nombrePlaneta;
    private String elementoPrincipal;
    private String categoria;
    private double distanciaSol;
    private Evento evento;

    /**
     * Constructor de Planeta
     * @param nombrePlaneta
     * @param elementoPrincipal
     * @param categoria
     * @param distanciaSol
     */
    public Planeta(String nombrePlaneta, String elementoPrincipal, String categoria, double distanciaSol) {
    this.nombrePlaneta = nombrePlaneta;
    this.elementoPrincipal = elementoPrincipal;
    this.categoria = categoria;
    this.distanciaSol = distanciaSol;
}
    // Lo pongo como comentario porque me da error al hacer la sobrecarga del constructor indicado en el enunciado
    /* public Planeta(String nombrePlaneta, String elementoPrincipal) {
        this.nombrePlaneta = nombrePlaneta;
        this.elementoPrincipal = elementoPrincipal;
        this.categoria = categoria;
        this.distanciaSol = distanciaSol;
    }*/

    /**
     * Sobrecaarga del constructor que inicializa el Planeta  con el nombre y el
     * elemento principal indicados por parámetros. La categoría se ajustará aleatoriamente
     * según el elemento principal y las restricciones indicadas en la práctica anterior,
     * mientras que la distancia al sol se randomizará (100% de prob.)
     * @param nombrePlaneta valor recibido por parámetro del nombre del Planeta
     * @param elementoPrincipal valor recibido por parámetro del elemento principal del Planeta
     */
    public Planeta(String nombrePlaneta, String elementoPrincipal) {
        this.nombrePlaneta = nombrePlaneta;
        this.elementoPrincipal = elementoPrincipal;

        double aleatorio = Math.random();

        if (elementoPrincipal.equals("Carbono")) {
            if (aleatorio < 0.20) {
                this.categoria = "Enano";
            } else {
                this.categoria = "Terrestre";
            }
        } else if (elementoPrincipal.equals("Hidrógeno")) {
            this.categoria = "Gigante helado";
        } else if (elementoPrincipal.equals("Nitrógeno")) {
            this.categoria = "Gaseoso";
        } else {
            System.err.println("Error. Ese elemento no es válido.");
            this.elementoPrincipal = "";
            this.categoria = "";
        }
        this.distanciaSol = Math.random() * 100 + 1;
    }

    /**
    * Getter del atributo NombrePlaneta.
    * @return el valor actual del atributo tipo String nombre del planeta.
    */
    public String getNombrePlaneta() {
        return nombrePlaneta;
        }

    /**
     * Getter del atributo Elemento principal.
     * @return el valor actual del atributo tipo String elemento principal.
     */
    public String getElementoPrincipal() {
        return elementoPrincipal;
        }

    /**
     * Getter del atributo Categoría
     * @return el valor actual del atributo tipo String categoría.
     */
    public String getCategoria() {
        return categoria;
        }
    /**
     * Getter del atributo Distancia al sol.
     * @return el valor actual del atributo tipo Double distancia al sol.
     */
    public double getDistanciaSol() {
        return distanciaSol;
        }

    /**
     * Getter para Evento
     * @return el valor actual de Evento
     */
    public Evento getEvento() {
        return evento;
    }

    /**
    * Setter del atributo nombre del planeta
    * @param nombrePlaneta valor candidato del atributo nombre del planeta.
    *                      Se comprueba que no esté vacío, ni contener espacios".
    */
    public void setNombrePlaneta(String nombrePlaneta) {
        if (!nombrePlaneta.isEmpty() && !nombrePlaneta.contains(" ")) {
            this.nombrePlaneta = nombrePlaneta;
        } else {
            System.err.println("El nombre del planeta no puede estar vacío ni contener espacios");
            this.nombrePlaneta = "";
            }
        }

    /**
     * Setter del atributo elemento principal.
     * @param elemento valor candidato del atributo Elemento principal. Se comprueba
     *                          que contenga uno de los valores válidos: Carbono, Hidrógeno, Nitrógeno.
     */
    public void setElementoPrincipal (String elemento){
        switch (elemento) {
            case "Carbono", "C", "Hidrógeno", "H", "Nitrógeno", "N":
                this.elementoPrincipal = elemento;
                break;
            default:
                System.err.println("Error. Ese elemento no es válido");
                this.elementoPrincipal = "";
            }
        }

    /**
     * Setter del atributo categoría.
     * @param categoria valor candidato del atributo Categoría. Se comprueba que contenga uno
     *                 de los valores válidos, respetando las mayúsculas:
     *                 Terrestre, Gaseoso, Gigante helado, Enano.
     */
    public void setCategoria (String categoria){
        switch (categoria) {
            case "Terrestre", "Gaseoso", "Gigante helado", "Enano":
                this.categoria = categoria;
                break;
            default:
                System.err.println("Error. Esa categoría no es válida");
                this.categoria = "";
            }
        }

    /**
     * Setter del atributo distancia al sol.
     * @param distanciaSol valor candidadto del atributo Distancia al Sol.
     */
    public void setDistanciaSol(double distanciaSol){
        this.distanciaSol = distanciaSol;
        }

    /**
     * Setter del atributo Evento
     * @param evento valor candidato de Evento.
     */
    public void setEvento(Evento evento){
        this.evento = evento;
        }

    /**
     * Clase equals que compara un planeta con otro planeta para comprobar si son iguales.
     */
    public boolean equals(Planeta otro) {
        if (!this.nombrePlaneta.equals(otro.nombrePlaneta))
            return false;
        if (this.elementoPrincipal != otro.elementoPrincipal)
            return false;
        if (this.categoria != otro.categoria)
            return false;
        if (this.distanciaSol != otro.distanciaSol)
            return false;
        if (this.evento != otro.evento)
            return false;
        return true;
        }

    /**
     * Clase toString que devuelve los valores actuales de nave.
     * @return cadena con los valores de todos los atributos.
     */
    public String toString() {
        String estado = "Nombre del Planeta: " + this.nombrePlaneta + "\n" +
                "Elemento principal: " + this.elementoPrincipal + "\n" +
                "Categoría: " + this.categoria + "\n" +
                "Distancia al sol: " + this.distanciaSol + "\n" +
                "Evento: " + this.evento;
        return estado;
        }

    /**
     * Constructor de copia
     * @param copia planeta que se copia
     */
    public Planeta (Planeta copia) {
       this.nombrePlaneta = copia.getNombrePlaneta();
       this.elementoPrincipal = copia.getElementoPrincipal();
       this.categoria = copia.getCategoria();
       this.distanciaSol = copia.getDistanciaSol();
       this.evento = copia.getEvento();
    }
    /**
     * El método generarEvento() ha pasado a ser de clase.
     * @param categoria del planeta.
     * @param c tipo de evento que se va a generar
     * @param p perjuicio incial del evento
     * @param f probabilidad incial de fracaso del evento
     * @return el evento generado con los valores correspondientes según las restricciones
     */
    public static Evento generaEvento(String categoria, String c, int p, double f) {
        Evento evento = new Evento();

        if (categoria.equals("Enano")) {
        } else if (categoria.equals("Gaseoso")) {
            if (c.equals("Tormenta solar")) {
                double aleatorio = Math.random();
                if (aleatorio <= 0.10) {
                    p += 10;
                }
            }
        } else if (categoria.equals("Gigante helado")) {
            if (c.equals("Piratas")) {
                    f += 0.15;
            }
        } else if (categoria.equals("Terrestre")) {
            if (c.equals("Asteroide en ruta")) {
                p += 5;
            }
        } else {
            System.err.println("Error. Ese planeta no es válido.");
            }
        evento.setTipo(c);
        evento.setPerjucio(p);
        evento.setFracaso(f);
        return evento;
    }

/**
 * Método para calcular el desvío de los años/luz al Sistema Solar según la categoría del planeta.
 * @return devuelve un entero que es la distancia en años/luz de desvío.
 */
public int calculoDesvio() {
        int desvio=0;
        switch (categoria) {
            case "Terrestre":
                desvio = (int) (Math.random() * 5) - 2;
                break;
            case "Enano":
                desvio = (int) (Math.random() * 5) - 1;
                break;
            case "Gaseoso":
                desvio = 0;
                break;
            case "Gigante helado":
                desvio = (int) (Math.random() * 8) - 5;
                break;
            default:
                System.err.println("Categoría de Planeta no válido.");
        }
        return desvio;
    }
}