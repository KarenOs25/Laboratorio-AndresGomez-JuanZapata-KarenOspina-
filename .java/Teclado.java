public class Teclado extends DispositivoEntrada {
    private static int contadorTeclados = 0;
    private final int idTeclado;

    /**
     * Constructor de Teclado.
     * @param tipoEntrada tipo de conexión (USB, Bluetooth...)
     * @param marca marca del teclado
     */
    public Teclado(String tipoEntrada, String marca) {
        super(tipoEntrada, marca);
        this.idTeclado = ++contadorTeclados;
    }
    public int getIdTeclado() {
        return idTeclado;
    }

    @Override
    public String toString() {
        return "Teclado {id=" + idTeclado + ", " + super.toString() + "}";
    }
}
