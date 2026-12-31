package GameMap;
import Locations.Planeta;
import Vehicles.Nave;
import java.util.Objects;

/**
 * Planifica los viajes de la Nave
 * @see Nave
 * @see Planeta
 */
public class Travesia {

    /**
     * Método para comprobar si la nave puede llegar al planeta destino.
     * @param nave nave que va a hacer la travesía.
     * @param destino al que quiere llegar.
     * @return true si puede realizar el viaje.
     */
    public static boolean planificarViaje(Nave nave, Planeta destino) {
        int distancia = (int) (destino.getDistanciaSol()+destino.calculoDesvio());
        if (nave.aptaParaVuelo()
                && nave.calcularDistancia() >= distancia) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Método que lleva a cabo la travesía, reduciendo los valores de combustible de nave
     * @param nave nave que va a hacer la travesía.
     * @param destino al que quiere llegar.
     * @return true si es posible llegar al destino.
     */
    public static boolean realizarViaje(Nave nave, Planeta destino) {

        int distancia = (int) (destino.getDistanciaSol()+destino.calculoDesvio());
        int paresMotores = nave.getNumMotores() / 2;
        double combustibleDistancia = 5.0 * nave.getPotencia() + 10.0 * paresMotores;

        int gasto = (int) (distancia * combustibleDistancia / (nave.getPotencia() + paresMotores));

        if (nave.aptaParaVuelo() && nave.calcularDistancia() >= distancia
                && nave.getCombustibleAct() >= gasto) {
            nave.setCombustibleAct(nave.getCombustibleAct() - gasto);
            return true;
        } else {
            return false;
        }
    }

    /**
     * Método RutaComercial que permite a la nave recibida por parámetros realizar un circuito
     * hasta quedarse sin combustible.
     * @param nave recibida por parámetro.
     * @param inicio planeta desde el que sale la nave.
     * @param fin planeta al que se dirige la nave.
     * @return el número de veces que hace el circuito.
     */
    public int rutaComercial(Nave nave, Planeta inicio, Planeta fin) {

        int vueltas = 0;
        int combustibleInicial = nave.getCombustibleAct();
        int combustibleRepostado = (int) (nave.getCombustibleMax() * 0.30);

        while (nave.aptaParaVuelo()) {
            if (!realizarViaje(nave, fin)) {
                return vueltas;
            }

            double aleatorio = Math.random();
            String tipoEvento;

            if (aleatorio < 0.33) {
                tipoEvento = "Piratas";
            } else if (aleatorio < 0.66) {
                tipoEvento = "Tormenta solar";
            } else {
                tipoEvento = "Asteroide en ruta";
            }

            int p = (int) (Math.random() * 16) + 5;
            double f = Math.random() * 75;

            Evento evento = Planeta.generaEvento(fin.getCategoria(), tipoEvento, p, f);

            aleatorio = Math.random() * 100;

            if (aleatorio > evento.getFracaso()) {
                nave.setCombustibleAct(
                        nave.getCombustibleAct() - evento.getPerjucio());
            }

            if (!nave.aptaParaVuelo()) {
                return vueltas;
            }

            if (!realizarViaje(nave, inicio)) {
                return vueltas;
            }

            aleatorio = Math.random();

            if (aleatorio < 0.33) {
                tipoEvento = "Piratas";
            } else if (aleatorio < 0.66) {
                tipoEvento = "Tormenta solar";
            } else {
                tipoEvento = "Asteroide en ruta";
            }
            p = (int) (Math.random() * 16) + 5;
            f = Math.random() * 75;

            evento = Planeta.generaEvento(inicio.getCategoria(), tipoEvento, p, f);
            aleatorio = Math.random() * 100;

            if (aleatorio > evento.getFracaso()) {
                nave.setCombustibleAct(
                        nave.getCombustibleAct() - evento.getPerjucio());
            }

            if (!nave.aptaParaVuelo()) {
                return vueltas;
            }
            vueltas++;

            int combustibleGastado =combustibleInicial - nave.getCombustibleAct();

            if (combustibleGastado <= combustibleRepostado) {
                System.out.println("El recorrido es óptimo.");
                return -1;
            }

            if (nave.getCombustibleAct() + combustibleRepostado > nave.getCombustibleMax()) {
                nave.setCombustibleAct(nave.getCombustibleMax());
            } else {
                nave.setCombustibleAct(nave.getCombustibleAct() + combustibleRepostado);
            }
            combustibleInicial = nave.getCombustibleAct();
        }
        return vueltas;
    }
}
