/**
 * Clase abstracta que representa una habitación genérica de hotel.
 * Contiene los atributos comunes y operaciones básicas.
 */
public abstract class Habitacion {

    /**
     * Tipos de cama disponibles.
     */
    public enum TipoCama {
        INDIVIDUAL,
        DOBLE,
        MATRIMONIAL,
        KINGSIZE
    }

    /**
     * Tipos de vista disponibles.
     */
    public enum TipoVista {
        INTERIOR,
        MAR,
        MONTAÑA,
        JARDIN,
        PISCINA,
        CIUDAD
    }

    // ATRIBUTOS
    private int numero;
    private double precioBase;
    private double precioActual;
    private boolean ocupada;
    private boolean habilitada;
    private TipoCama cama;
    private TipoVista vistas;
    private boolean banyoPrivado;

    /**
     * Constructor por defecto.
     */
    public Habitacion() {
        this.numero = 0;
        this.precioBase = 0;
        this.precioActual = 0;
        this.cama = TipoCama.INDIVIDUAL;
        this.vistas = TipoVista.INTERIOR;
        this.habilitada = false;
        this.ocupada = false;
        this.banyoPrivado = false;
    }

    /**
     * Constructor con datos básicos, sin precio.
     *
     * @param numero número de habitación
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Habitacion(int numero, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        this.numero = numero;
        this.precioBase = 0;
        this.precioActual = 0;
        this.cama = cama;
        this.vistas = vistas;
        this.habilitada = false;
        this.ocupada = false;
        this.banyoPrivado = banyoPrivado;
    }

    /**
     * Constructor completo.
     *
     * @param numero número de habitación
     * @param precioBase precio base
     * @param cama tipo de cama
     * @param vistas tipo de vistas
     * @param banyoPrivado indica si tiene baño privado
     */
    public Habitacion(int numero, double precioBase, TipoCama cama, TipoVista vistas, boolean banyoPrivado) {
        this.numero = numero;
        this.precioBase = precioBase;
        this.precioActual = precioBase;
        this.cama = cama;
        this.vistas = vistas;
        this.habilitada = false;
        this.ocupada = false;
        this.banyoPrivado = banyoPrivado;
        cambiarPrecioActual();
    }

    /**
     * Cambia el estado de ocupación de la habitación.
     */
    public void cambiarDisponibilidad() {
        this.ocupada = !this.ocupada;
    }

    /**
     * Cambia el estado de habilitación de la habitación.
     */
    public void cambiarHabilitada() {
        this.habilitada = !this.habilitada;
    }

    /**
     * Recalcula el precio actual según las características.
     * Debe implementarse en las clases hijas.
     */
    protected abstract void cambiarPrecioActual();

    /**
     * Muestra la información de la habitación en una sola cadena.
     * Debe implementarse en las clases hijas.
     */
    @Override
    public abstract String toString();

    /**
     * @return número de habitación
     */
    public int getNumero() {
        return numero;
    }

    /**
     * @param numero nuevo número de habitación
     */
    public void setNumero(int numero) {
        this.numero = numero;
    }

    /**
     * @return precio base
     */
    public double getPrecioBase() {
        return precioBase;
    }

    /**
     * @param precio nuevo precio base
     */
    public void setPrecioBase(double precio) {
        this.precioBase = precio;
    }

    /**
     * @return precio actual
     */
    public double getPrecioActual() {
        return precioActual;
    }

    /**
     * Modifica el precio actual.
     *
     * @param precio nuevo precio actual
     */
    protected void setPrecioActual(double precio) {
        this.precioActual = precio;
    }

    /**
     * @return true si está ocupada
     */
    public boolean isOcupada() {
        return ocupada;
    }

    /**
     * @param ocupada nuevo estado de ocupación
     */
    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    /**
     * @return true si está habilitada
     */
    public boolean isHabilitada() {
        return habilitada;
    }

    /**
     * @param habilitada nuevo estado de habilitación
     */
    public void setHabilitada(boolean habilitada) {
        this.habilitada = habilitada;
    }

    /**
     * @return tipo de cama
     */
    public TipoCama getCama() {
        return cama;
    }

    /**
     * @param cama nuevo tipo de cama
     */
    public void setCama(TipoCama cama) {
        this.cama = cama;
    }

    /**
     * @return tipo de vistas
     */
    public TipoVista getVistas() {
        return vistas;
    }

    /**
     * @param vistas nuevo tipo de vistas
     */
    public void setVistas(TipoVista vistas) {
        this.vistas = vistas;
    }

    /**
     * @return true si tiene baño privado
     */
    public boolean getBanyoPrivado() {
        return banyoPrivado;
    }

    /**
     * Modifica si la habitación tiene baño privado
     * y actualiza el precio.
     *
     * @param banyoPrivado nuevo valor
     */
    public void setBanyoPrivado(boolean banyoPrivado) {
        this.banyoPrivado = banyoPrivado;
        cambiarPrecioActual();
    }
}