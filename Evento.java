package GameMap;

/**
 * Clase que representa los eventos que pueden afectar a la nave durante la travesía.
 * @author Noelia Sánchez
 * @version 1.0
 */
public class Evento {
    private String tipo;
    private int perjuicio;
    private double fracaso;

    /**
     * Contructor por defecto de Evento.
     */
    public Evento() {
        tipo = "";
        perjuicio = 0;
        fracaso = 0.0;
    }

    /**
     * SObrecarga del constructor que incializa Evento con la categoría recibida por
     * parámetros. El perjuicio y el valor de fracaso se asignarán según las
     * restricciones indicadas en la práctica anterior.
     * @param tipo valor de la categoría recibida por parámetro.
     *             Pueden ser Piratas, Tormenta solar, Asteroide en ruta.
     */
    public Evento(String tipo) {
        this.tipo = tipo;
        int perjuicio = (int) (Math.random() * 16) + 5;
        double fracaso = Math.random() * 75;
        this.perjuicio = perjuicio;
        this.fracaso = fracaso;
    }

    /**
     * Sbrecarga del constructor que inicializa Evento con el tipo y el perjuicio
     * recibidos por parámetros. Fracaso es aleatorio.
     * @param tipo
     * @param perjuicio
     */
    public Evento(String tipo, int perjuicio) {
        this.tipo = tipo;
        this.perjuicio = perjuicio;
        double fracaso = Math.random() * 75;
    }

    /**
     * Getter del atributo nombre.
     * @return el valor actual del atributo tipo String tipo.
     */
    public String getTipo() {
        return tipo;
    }

    /**
     * Getter del atributo perjuicio.
     * @return el valor actual del atributo tipo Int perjuicio.
     */
    public int getPerjucio() {
        return perjuicio;
    }

    /**
     * Getter del atributo fracaso.
     * @return el valor actual del atributo tipo Double fracaso.
     */
    public double getFracaso() {
        return fracaso;
    }

    /**
     * Setter del atributo tipo de evento.
     * @param tipo valor candidato del atributo tipo.
     *             Pueden ser: piratas, tormenta solar o asteroide en ruta.
     */
    public void setTipo(String tipo) {
        switch (tipo) {
            case "Piratas", "Tormenta solar", "Asteroide en ruta":
                this.tipo = tipo;
                break;
            default:
                System.err.println("Error. Ese tipo de evento no está permitido.");
                this.tipo = "";
        }
    }

    /**
     * Setter del atributo perjuicio de evento.
     * @param perjuicio valor candidato del atributo perjuicio.
     *                  Se comprueba que esté comprendido entre 5 y 20".
     */
    public void setPerjucio(int perjuicio) {
        if (perjuicio >= 5 && perjuicio <= 20) {
            this.perjuicio = perjuicio;
        } else {
            System.err.println("Error. El valor del perjuicio debe estar entre 5 y 20");
            this.perjuicio = 0;
        }
    }

    /**
     * Setter del atributo fracaso de evento.
     * @param fracaso valor candidato del atributo fracaso.
     *                Se comprueba que esté entre 0 y 75.
     */
    public void setFracaso(double fracaso) {
        if (fracaso >= 0.0 && fracaso <= 75.0) {
            this.fracaso = fracaso;
        } else {
            System.err.println("Error. El valor de fracaso debe estar entre 0 y 75");
            this.fracaso = 0.0;
        }
    }

    /**
     * Clase equals que compara un evento con otro evento para comprobar si son iguales.
     */
    public boolean equals(Evento otro) {
        if (!this.tipo.equals(otro.tipo))
            return false;
        if (this.perjuicio != otro.perjuicio)
            return false;
        if (this.fracaso != otro.fracaso)
            return false;
        return true;
    }

    /**
     * Clase toString que devuelve los valores actuales de evento.
     * @return cadena con los valores de todos los atributos.
     */
    public String toString() {
        String estado = "El tipo de evento es: " + this.tipo + "\n" +
                "El nivel de perjuicio es: " + this.perjuicio + "\n" +
                "El nivel de fracaso es: " + this.fracaso;
        return estado;
    }

    /**
     * Constructor de copia
     * @param copia evento que se copia
     */
    public Evento (Evento copia) {
        this.tipo = copia.getTipo();
        this.perjuicio = copia.getPerjucio();
        this.fracaso = copia.getFracaso();
    }
}
