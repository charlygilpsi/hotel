/**
 * Clase que representa una habitación sencilla.
 * Hereda de Habitacion y añade estado de humedades y cucarachas.
 */
public class Sencilla extends Habitacion {

    // ATRIBUTOS
    private boolean humedades;
    private boolean cucarachas;

    /**
     * Constructor por defecto.
     */
    public Sencilla() {
        this.cucarachas = true;
        this.humedades = true;
    }

    /**
     * Constructor con datos básicos, sin precio.
     *
     * @param numero número de habitación
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Sencilla(int numero, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, cama, vistas, banyoPrivado);
        this.cucarachas = true;
        this.humedades = true;
        cambiarPrecioActual();
    }

    /**
     * Constructor con precio base.
     *
     * @param numero número de habitación
     * @param precioBase precio base
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Sencilla(int numero, double precioBase, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, precioBase, cama, vistas, banyoPrivado);
        this.cucarachas = true;
        this.humedades = true;
        cambiarPrecioActual();
    }

    /**
     * Constructor completo.
     *
     * @param numero número de habitación
     * @param precioBase precio base
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     * @param cucarachas indica si hay cucarachas
     * @param humedades indica si hay humedades
     */
    public Sencilla(int numero, double precioBase, TipoCama cama, TipoVista vistas, boolean banyoPrivado, boolean cucarachas, boolean humedades) {
        super(numero, precioBase, cama, vistas, banyoPrivado);
        this.cucarachas = cucarachas;
        this.humedades = humedades;
        cambiarPrecioActual();
    }

    /**
     * Recalcula el precio actual según las mejoras de la habitación.
     */
    @Override
    protected void cambiarPrecioActual() {
        double porcentaje = 0;

        if (getBanyoPrivado()) porcentaje += 0.25;
        if (!cucarachas) porcentaje += 0.25;
        if (!humedades) porcentaje += 0.25;

        setPrecioActual(getPrecioBase() * (1 + porcentaje));
    }

    /**
     * Muestra la información de la habitación sencilla en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== HABITACIÓN " + getNumero() + " ==========" +
            "\nTipo:            " + this.getClass().getSimpleName() +
            "\nCama:            " + getCama() +
            "\nVistas:          " + getVistas() +
            "\nBaño privado:    " + (getBanyoPrivado() ? "Sí" : "No") +
            "\nHabilitada:      " + (isHabilitada() ? "Sí" : "No") +
            "\nOcupada:         " + (isOcupada() ? "Sí" : "No") +
            "\nHumedades:       " + (humedades ? "Sí" : "No") +
            "\nCucarachas:      " + (cucarachas ? "Sí" : "No") +
            "\nPrecio base:     " + String.format("%.2f $", getPrecioBase()) +
            "\nPrecio actual:   " + String.format("%.2f $", getPrecioActual()) +
            "\n=========================================";
    }

    /**
     * @return true si hay cucarachas
     */
    public boolean getCucarachas() {
        return cucarachas;
    }

    /**
     * Modifica el estado de cucarachas y actualiza el precio.
     *
     * @param cucarachas nuevo valor
     */
    public void setCucarachas(boolean cucarachas) {
        this.cucarachas = cucarachas;
        cambiarPrecioActual();
    }

    /**
     * @return true si hay humedades
     */
    public boolean getHumedades() {
        return humedades;
    }

    /**
     * Modifica el estado de humedades y actualiza el precio.
     *
     * @param humedades nuevo valor
     */
    public void setHumedades(boolean humedades) {
        this.humedades = humedades;
        cambiarPrecioActual();
    }
}