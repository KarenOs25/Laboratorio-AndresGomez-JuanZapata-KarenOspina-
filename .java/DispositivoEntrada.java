public class DispositivoEntrada {
    private String tipoEntrada;
    private String marca;

    /**
     * Constructor parametrizado.
     * @param tipoEntrada tipo de conexión/entrada del dispositivo
     * @param marca marca del dispositivo
     */
    public DispositivoEntrada(String tipoEntrada, String marca) {
        this.tipoEntrada = tipoEntrada;
        this.marca = marca;
    }

    public String getTipoEntrada() {
        return tipoEntrada;
    }

    public void setTipoEntrada(String tipoEntrada) {
        this.tipoEntrada = tipoEntrada;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * toString sobrescrito para mostrar una representación legible del dispositivo.
     * */
    @Override
    public String toString() {
        return "TipoEntrada: " + tipoEntrada + ", Marca: " + marca;
    }
}
