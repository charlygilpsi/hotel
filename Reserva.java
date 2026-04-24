/**
 * Clase que representa una reserva de hotel.
 * Contiene la información del cliente, habitación, fechas y precio total.
 */
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Reserva {

    // ATRIBUTOS
    private Cliente cliente;
    private Habitacion habitacion;
    private Front front;
    private LocalDate fechaSeHizoLaReserva;
    private LocalDate fechaInicioEstancia;
    private LocalDate fechaFinEstancia;
    private int cantidadNoches;
    private double precioTotal;

    /**
     * Constructor principal de la reserva.
     *
     * @param cliente cliente que realiza la reserva
     * @param habitacion habitación reservada
     * @param front recepcionista que gestiona la reserva
     * @param fechaInicioEstancia fecha de inicio de la estancia
     * @param fechaFinEstancia fecha de fin de la estancia
     */
    public Reserva(Cliente cliente, Habitacion habitacion, Front front, LocalDate fechaInicioEstancia, LocalDate fechaFinEstancia) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.front = front;
        this.fechaSeHizoLaReserva = LocalDate.now();
        this.fechaInicioEstancia = fechaInicioEstancia;
        this.fechaFinEstancia = fechaFinEstancia;
        this.cantidadNoches = calcularCantidadNoches();
        this.precioTotal = calcularPrecioTotal();
    }

    /**
     * Constructor alternativo de la reserva.
     *
     * @param cliente cliente que realiza la reserva
     * @param habitacion habitación reservada
     * @param front recepcionista que gestiona la reserva
     * @param fechaSeHizoLaReserva fecha en que se realizó la reserva
     * @param fechaInicioEstancia fecha de inicio de la estancia
     * @param fechaFinEstancia fecha de fin de la estancia
     */
    public Reserva(Cliente cliente, Habitacion habitacion, Front front, LocalDate fechaSeHizoLaReserva, LocalDate fechaInicioEstancia, LocalDate fechaFinEstancia) {
        this.cliente = cliente;
        this.habitacion = habitacion;
        this.front = front;
        this.fechaSeHizoLaReserva = fechaSeHizoLaReserva;
        this.fechaInicioEstancia = fechaInicioEstancia;
        this.fechaFinEstancia = fechaFinEstancia;
        this.cantidadNoches = calcularCantidadNoches();
        this.precioTotal = calcularPrecioTotal();
    }

    /**
     * Calcula el precio total de la reserva según el precio de la habitación
     * y el número de noches.
     *
     * @return precio total de la reserva
     */
    private double calcularPrecioTotal() {
        return habitacion.getPrecioActual() * cantidadNoches;
    }

    /**
     * Calcula la cantidad de noches de la reserva.
     * Comprueba si existen las fechas de inicio y fin.
     * 
     * @return cantidad de noches de la reserva (0 si no existe fecha de inicio o fecha de fin)
     */
    private int calcularCantidadNoches() {
        int cantidadNoches = 0;
        if (this.fechaInicioEstancia != null && fechaFinEstancia != null) {
            cantidadNoches = (int)ChronoUnit.DAYS.between(fechaInicioEstancia, fechaFinEstancia);
        }

        return cantidadNoches;
    }

    /**
     * Muestra la información de la reserva en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== DATOS DE LA RESERVA ==========" +
            "\nCliente:            " + getCliente().getNombreCompleto() +
            "\nHabitación:         " + getHabitacion().getNumero() +
            "\nFront:              " + getFront().getNombreCompleto() +
            "\nFecha de Creación:  " + fechaSeHizoLaReserva +
            "\nInicio de Estancia: " + fechaInicioEstancia +
            "\nFin de Estancia:    " + fechaFinEstancia +
            "\nCantidad de noches: " + cantidadNoches +
            "\nPrecio:             " + String.format("%.2f $", precioTotal) +
            "\n=========================================";
    }

    /*
    private Cliente cliente;
    private Habitacion habitacion;
    private Front front;
    private LocalDate fechaSeHizoLaReserva;
    private LocalDate fechaInicioEstancia;
    private LocalDate fechaFinEstancia;
    private int cantidadNoches;
    private double precioTotal;
     */

    /**
     * @return cliente de la reserva
     */
    public Cliente getCliente() {
        return cliente;
    }

    /**
     * @param cliente nuevo cliente
     */
    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    /**
     * @return habitación de la reserva
     */
    public Habitacion getHabitacion() {
        return habitacion;
    }

    /**
     * @param habitacion nueva habitación
     */
    public void setHabitacion(Habitacion habitacion) {
        this.habitacion = habitacion;
    }

    /**
     * @return recepcionista que gestionó la reserva
     */
    public Front getFront() {
        return front;
    }

    /**
     * @param front nuevo recepcionista
     */
    public void setFront(Front front) {
        this.front = front;
    }

    /**
     * @return fecha en la que se hizo la reserva
     */
    public LocalDate getFechaSeHizoLaReserva() {
        return fechaSeHizoLaReserva;
    }

    /**
     * @param fechaSeHizoLaReserva nueva fecha de creación
     */
    public void setFechaSeHizoLaReserva(LocalDate fechaSeHizoLaReserva) {
        this.fechaSeHizoLaReserva = fechaSeHizoLaReserva;
    }

    /**
     * @return fecha de inicio de estancia
     */
    public LocalDate getFechaInicioEstancia() {
        return fechaInicioEstancia;
    }

    /**
     * Setter para cambiar fecha de inicio de estancia.
     * Actualiza la cantidad de noches de la estancia y el precio total.
     * 
     * @param fechaInicioEstancia nueva fecha de inicio
     */
    public void setFechaInicioEstancia(LocalDate fechaInicioEstancia) {
        this.fechaInicioEstancia = fechaInicioEstancia;
        cantidadNoches = calcularCantidadNoches();
        precioTotal = calcularPrecioTotal();
    }

    /**
     * @return fecha de fin de estancia
     */
    public LocalDate getFechaFinEstancia() {
        return fechaFinEstancia;
    }

    /**
     * Setter para cambiar fecha de fin de estancia.
     * Actualiza la cantidad de noches de la estancia y el precio total.
     * 
     * @param fechaFinEstancia nueva fecha de fin
     */
    public void setFechaFinEstancia(LocalDate fechaFinEstancia) {
        this.fechaFinEstancia = fechaFinEstancia;
        cantidadNoches = calcularCantidadNoches();
        precioTotal = calcularPrecioTotal();
    }

    /**
     * @return número de noches de la reserva
     */
    public int getCantidadNoches() {
        return cantidadNoches;
    }

    /**
     * Modifica el número de noches de la reserva.
     *
     * @param cantidadNoches nuevo valor de noches
     */
    public void setDiasTotales(int cantidadNoches) {
        this.cantidadNoches = cantidadNoches;
    }
}