public class Raton extends DispositivoEntrada {    
    private static int contadorRatones = 0;
    private final int idRaton;

    /**
     * Constructor de Raton.
     * @param tipoEntrada tipo de conexión (USB, Bluetooth...)
     * @param marca marca del ratón
     */
    public Raton(String tipoEntrada, String marca) {
        super(tipoEntrada, marca);
        this.idRaton = ++contadorRatones;
    }

    public int getIdRaton() {
        return idRaton;
    }

    @Override
    public String toString() {
        return "Raton {id=" + idRaton + ", " + super.toString() + "}";
    }
}
