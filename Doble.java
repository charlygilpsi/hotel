/**
 * Clase que representa una habitación doble.
 * Añade servicios adicionales como cuna y televisión.
 */
public class Doble extends Habitacion {

    // ATRIBUTOS
    private boolean servicioCuna;
    private boolean television;

    /**
     * Constructor por defecto.
     */
    public Doble() {
        this.servicioCuna = false;
        this.television = false;
    }

    /**
     * Constructor con datos básicos, sin precio.
     *
     * @param numero número de habitación
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Doble(int numero, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, cama, vistas, banyoPrivado);
        this.servicioCuna = false;
        this.television = false;
    }

    /**
     * Constructor con precio base.
     *
     * @param numero número de habitación
     * @param precio precio base
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Doble(int numero, double precio, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        super(numero, precio, cama, vistas, banyoPrivado);
        this.servicioCuna = false;
        this.television = false;
        cambiarPrecioActual();
    }

    /**
     * Constructor completo.
     *
     * @param numero número de habitación
     * @param precio precio base
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     * @param servicioCuna indica si tiene cuna
     * @param television indica si tiene televisión
     */
    public Doble(int numero, double precio, TipoCama cama, TipoVista vistas, boolean banyoPrivado, boolean servicioCuna, boolean television) {
        super(numero, precio, cama, vistas, banyoPrivado);
        this.servicioCuna = servicioCuna;
        this.television = television;
        cambiarPrecioActual();
    }

    /**
     * Recalcula el precio actual según los servicios incluidos.
     */
    @Override
    protected void cambiarPrecioActual() {
        double porcentaje = 0;

        if (getBanyoPrivado()) porcentaje += 0.25;
        if (servicioCuna) porcentaje += 0.25;
        if (television) porcentaje += 0.25;

        setPrecioActual(getPrecioBase() * (1 + porcentaje));
    }

    /**
     * Muestra la información de la habitación doble en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== HABITACIÓN " + getNumero() + " ==========" +
            "\nTipo:             " + this.getClass().getSimpleName() +
            "\nCama:             " + getCama() +
            "\nVistas:           " + getVistas() +
            "\nBaño privado:     " + (getBanyoPrivado() ? "Sí" : "No") +
            "\nHabilitada:       " + (isHabilitada() ? "Sí" : "No") +
            "\nOcupada:          " + (isOcupada() ? "Sí" : "No") +
            "\nServicio de cuna: " + (servicioCuna ? "Sí" : "No") +
            "\nTelevisión:       " + (television ? "Sí" : "No") +
            "\nPrecio base:      " + String.format("%.2f $", getPrecioBase()) +
            "\nPrecio actual:    " + String.format("%.2f $", getPrecioActual()) +
            "\n=========================================";
    }

    /**
     * @return true si tiene servicio de cuna
     */
    public boolean getServicioCuna() {
        return servicioCuna;
    }

    /**
     * @param servicioCuna nuevo estado del servicio de cuna
     */
    public void setServicioCuna(boolean servicioCuna) {
        this.servicioCuna = servicioCuna;
        cambiarPrecioActual();
    }

    /**
     * @return true si tiene televisión
     */
    public boolean getTelevision() {
        return television;
    }

    /**
     * @param television nuevo estado de televisión
     */
    public void setTelevision(boolean television) {
        this.television = television;
        cambiarPrecioActual();
    }
}