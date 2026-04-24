/**
 * Clase que representa una habitación tipo suite.
 * Añade servicios premium como minibar y jacuzzi.
 */
public class Suite extends Habitacion {

    // ATRIBUTOS
    private boolean minibar;
    private boolean jacuzzi;

    /**
     * Constructor por defecto.
     */
    public Suite() {
        this.minibar = false;
        this.jacuzzi = false;
    }

    /**
     * Constructor con datos básicos, sin precio.
     *
     * @param numero número de habitación
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Suite(int numero, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, cama, vistas, banyoPrivado);
        this.minibar = false;
        this.jacuzzi = false;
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
    public Suite(int numero, double precioBase, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, precioBase, cama, vistas, banyoPrivado);
        this.minibar = false;
        this.jacuzzi = false;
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
     * @param minibar indica si tiene minibar
     * @param jacuzzi indica si tiene jacuzzi
     */
    public Suite(int numero, double precioBase, TipoCama cama, TipoVista vistas, boolean banyoPrivado, boolean minibar, boolean jacuzzi) {
        super(numero, precioBase, cama, vistas, banyoPrivado);
        this.minibar = minibar;
        this.jacuzzi = jacuzzi;
        cambiarPrecioActual();
    }

    /**
     * Recalcula el precio actual según los servicios de la suite.
     */
    @Override
    protected void cambiarPrecioActual() {
        double porcentaje = 0;

        if (getBanyoPrivado()) porcentaje += 0.25;
        if (minibar) porcentaje += 0.25;
        if (jacuzzi) porcentaje += 0.25;

        setPrecioActual(getPrecioBase() * (1 + porcentaje));
    }

    /**
     * Muestra la información de la habitación suite en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== HABITACIÓN " + getNumero() +  " ==========" +
            "\nTipo:            " + this.getClass().getSimpleName() +
            "\nCama:            " + getCama() +
            "\nVistas:          " + getVistas() +
            "\nBaño privado:    " + (getBanyoPrivado() ? "Sí" : "No") +
            "\nHabilitada:      " + (isHabilitada() ? "Sí" : "No") +
            "\nOcupada:         " + (isOcupada() ? "Sí" : "No") +
            "\nMinibar:         " + (minibar ? "Sí" : "No") +
            "\nJacuzzi:         " + (jacuzzi ? "Sí" : "No") +
            "\nPrecio base:     " + String.format("%.2f $", getPrecioBase()) +
            "\nPrecio actual:   " + String.format("%.2f $", getPrecioActual()) +
            "\n=========================================";
    }

    /**
     * @return true si tiene minibar
     */
    public boolean getMinibar() {
        return minibar;
    }

    /**
     * @param minibar nuevo estado del minibar
     */
    public void setMinibar(boolean minibar) {
        this.minibar = minibar;
        cambiarPrecioActual();
    }

    /**
     * @return true si tiene jacuzzi
     */
    public boolean getJacuzzi() {
        return jacuzzi;
    }

    /**
     * @param jacuzzi nuevo estado del jacuzzi
     */
    public void setJacuzzi(boolean jacuzzi) {
        this.jacuzzi = jacuzzi;
        cambiarPrecioActual();
    }
}