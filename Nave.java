package Vehicles;
/**
 * Clase que representa una nave espacial, con su nombre, combustible máximo,
 * combustible actual, número de motores y potencia.
 * @author Noelia Sánchez
 * @version 1.0
 */

public class Nave {
    private String nombre;
    private int combustibleMax = 1000;
    private int combustibleAct = 0;
    private int numMotores;
    private double potencia;

    /**
     * Constructor por defecto de Nave.
     */
    public Nave (String nombre, int combustibleMax, int combustibleAct, int numMotores, double potencia) {
    setNombre(nombre);
    setCombustibleMax(combustibleMax);
    setCombustibleAct(combustibleAct);
    setNumMotores(numMotores);
    setPotencia(potencia);
    }

    /**
     * Sobrecarga del constructor Nave con su nombre recibido por
     * parámetros, potencia 0 y valores aleatorios en combustible y motores.
     * @param nombre valor recibido por parámetros para el nombre
     */
    public Nave (String nombre){
        int combustible = (int) (Math.random() * 1000)+1;
        int motores = (int) (Math.random() * 9);
        this.nombre = nombre;
        this.combustibleMax = combustibleMax;
        this.combustibleAct = combustible;
        this.numMotores = motores;
        potencia=0;
    }

    /**
     * Sobrecarga del constructor Nave con su nombre y el valor
     * máximo de combustible obtenido por parámetros. La potencia se
     * inicializa a 0 y los motores a un valor aleatorio válido.
     * @param nombre valor recibido por parámetro para el nombre
     * @param combMax valor recibido por parámetro para el máximo de combustible
     */
    public Nave (String nombre, int combMax){
        int motores = (int) (Math.random() * 9);
        this.nombre = nombre;
        this.combustibleMax = combMax;
        this.combustibleAct = combustibleAct;
        this.numMotores = motores;
        potencia=0;
    }

    /**
     * Sobrecarga del constructor Nave que inicialice la Nave con todos los valores
     * de sus atributos obtenidos por parámetros.
     * @param nombre valor recibido por parámetro para el nombre de la nave
     * @param combustibleMax valor recibido por parámetro para el máximo de combustible
     * @param combustibleAct valor recibido por paraámetro para el combustible actual
     * @param numMotores valor recibido por parámetro del número de motores
     * @param potencia valor recibido por parámetros de la potencia de la nave
     */
    public Nave (String nombre, int combustibleMax, int combustibleAct, int numMotores, int potencia) {
        this.nombre = nombre;
        this.combustibleMax = combustibleMax;
        this.combustibleAct = combustibleAct;
        this.numMotores = numMotores;
        this.potencia = potencia;
    }

    /**
     * Getter del atributo nombre.
     * @return el valor actual del atributo tipo String nombre.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Getter del atributo combustible máximo.
     * @return el valor actual del atributo tipo Int combustible máximo.
     */
    public int getCombustibleMax() {
        return combustibleMax;
    }

    /**
     * Getter del atributo combustible actual.
     * @return el valor actual del atributo tipo Int combustible actual.
     */
    public int getCombustibleAct() {
        return combustibleAct;
    }

    /**
     * Getter del atributo número de motores.
     * @return el valor actual del atributo tipo Int número de motores.
     */
    public int getNumMotores() {
        return numMotores;
    }

    /**
     * Getter del atributo potencia.
     * @return el valor actual del atributo tipo Double potencia.
     */
    public double getPotencia() {
        return potencia;
    }

    /**
     * Setter del atributo nombre.
     * @param nombre valor candidato del atributo nombre. Se comprueba que no esté
     *               vacío, tener menos de 2 caracteres, ni llamarse "Enterprise" o
     *               "Halcón Milenario".
     */
    public void setNombre(String nombre) {
        if (!nombre.isEmpty() && nombre.trim().length() >= 2
                && !nombre.toLowerCase().contains("enterprise")
                && !nombre.toLowerCase().contains("halcón milenario")) {
            this.nombre = nombre;
        } else {
            System.err.println("Nombre inválido: tiene que tener al menos 2 caracteres, y no puede" +
                    "usarse Enterprise ni Halcón Milenario.");
        }
    }

    /**
     * Setter del atributo combustible máximo.
     * @param combustibleMax valor candidato del atributo combustible máximo.
     *                       Se comprueba que no sea inferior a 0 ni superior a 1000.
     */
    public void setCombustibleMax(int combustibleMax) {
        if (combustibleMax > 0 && combustibleMax <= 1000) {
            this.combustibleMax = combustibleMax;
            if (combustibleAct > combustibleMax) {
                combustibleAct = combustibleMax;
            }
        } else {
            System.err.println("El combustible debe estar entre 0 y 1000");
            this.combustibleMax = 0;
        }
    }

    /**
     * Setter del atributo combustible actual.
     * @param combustibleAct valor candidato del atributo combustible actual.
     *                       Se comprueba que no sea superior al combustible actual.
     */
    public void setCombustibleAct(int combustibleAct) {
        if (combustibleAct < 0 || combustibleAct > combustibleMax) {
            System.err.println("El combustible debe estar entre 0 y 1000");
            this.combustibleAct = 0;
        } else {
            this.combustibleAct = combustibleAct;
        }
    }

    /**
     * Setter del atributo número de motores.
     * @param numMotores valor candidato del atributo número de motores.
     *                   *                       Se comprueba que no sea inferior a 0 ni mayor que 8.
     */
    public void setNumMotores(int numMotores) {
        if (numMotores >= 0 && numMotores <= 8) {
            this.numMotores = numMotores;
        } else {
            System.err.println("El motores debe estar entre 0 y 8");
            this.numMotores = 0;
        }
    }

    /**
     * Setter del atributo potencia.
     * @param potencia valor cancidato del atributo potencia.
     */
    public void setPotencia(double potencia) {
        this.potencia = potencia;
    }

    /**
     * Clase clone que crea una copia de la nave actual.
     * @return una nueva nave con los mismos atributos.
     */
    public Nave clone() {
        Nave clon = new Nave(this);
        return clon;
    }

    /**
     * Constructor de copia
     * @param copia nave que se copia
     */
    public Nave (Nave copia) {
        this.nombre = copia.getNombre();
        this.combustibleMax = copia.getCombustibleMax();
        this.combustibleAct = copia.getCombustibleAct();
        this.numMotores = copia.getNumMotores();
        this.potencia = copia.getPotencia();
    }
    /**
     * Clase equals que compara nave con otra nave para comprobar si son iguales.
     */
     public boolean equals(Nave otro) {
        if (!this.nombre.equals(otro.nombre))
            return false;
        if (this.combustibleMax != otro.combustibleMax)
            return false;
        if (this.combustibleAct != otro.combustibleAct)
            return false;
        if (this.numMotores != otro.numMotores)
            return false;
        return true;
    }

    /**
     * Clase toString que devuelve los valores actuales de nave.
     * @return cadena con los valores de todos los atributos.
     */
    public String toString() {
        String estado = "Nombre de la nave: " + this.nombre + "\n" +
                "Combustible Máximo: " + this.combustibleMax + "\n" +
                "Combustible Actual: " + this.combustibleAct + "\n" +
                "Número de motores: " + this.numMotores + "\n" +
                "Potencia: " + this.potencia;
        return estado;
    }

    /**
     * Método para calcular la distancia en años luz que puede recorrer la nave
     * según condiciones del enunciado.
     * @return la distancia a recorrer con la potencia. motores y combustibles actuales.
     */
    public int calcularDistancia() {
    if (potencia<=0 || combustibleAct<=0) {
        return 0;
    }
    int paresMotores = numMotores/2;
    double combustibleDistancia =5.0*potencia + 10.0*paresMotores;
    double distancia = (combustibleAct/combustibleDistancia) * (potencia+paresMotores);
    return (int) distancia;
}
    /**
     * Método para saber si la nave está apta para volar.
     * @return true si hay combustible y potencia suficiente para emprender un viaje.
     */
    public boolean aptaParaVuelo() {
        if (combustibleAct>0 && potencia>0 && numMotores>0) {
            return true;
        } else {
            return false;
        }
    }
}








