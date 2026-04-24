/**
 * Clase que representa al recepcionista del hotel.
 * Gestiona reservas, check-out y habilitación de habitaciones.
 */
import java.time.LocalDate;

public class Front {

    // ATRIBUTOS
    private int idFront;
    private String nombreCompleto;

    /**
     * Constructor de Front.
     *
     * @param idFront identificador del recepcionista
     * @param nombreCompleto nombre completo del recepcionista
     */
    public Front(int idFront, String nombreCompleto) {
        this.idFront = idFront;
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Crea una nueva reserva para un cliente.
     * Cambia el estado de la habitación a ocupada.
     *
     * @param cliente cliente que realiza la reserva
     * @param habitacion habitación reservada
     * @param fechaInicioEstancia fecha de inicio de la estancia
     * @param fechaFinEstancia fecha de fin de la estancia
     * @return nueva reserva creada
     */
    public Reserva crearReserva(Cliente cliente, Habitacion habitacion, LocalDate fechaInicioEstancia, LocalDate fechaFinEstancia) {
        habitacion.setOcupada(true);
        return new Reserva(cliente, habitacion, this, fechaInicioEstancia, fechaFinEstancia);
    }

    /**
     * Gestiona el check-out de una reserva.
     * Libera y deshabilita la habitación asociada.
     *
     * @param reserva reserva a finalizar
     */
    public void gestionarCheckOut(Reserva reserva) {
        reserva.getHabitacion().setOcupada(false);
        reserva.getHabitacion().setHabilitada(false);
    }

    /**
     * Habilita una habitación para su uso.
     *
     * @param habitacion habitación a habilitar
     */
    public void habilitarHabitacion(Habitacion habitacion) {
        habitacion.setHabilitada(true);
    }

    /**
     * Muestra la información del Front en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== DATOS DEL FRONT ==========" +
            "\nNombre Completo:  " + nombreCompleto +
            "\nID:               " + idFront +
            "\n=========================================";
    }

    /**
     * @return id del recepcionista
     */
    public int getIdFront() {
        return idFront;
    }

    /**
     * @param idFront nuevo id del recepcionista
     */
    public void setIdFront(int idFront) {
        this.idFront = idFront;
    }

    /**
     * @return nombre completo del recepcionista
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * @param nombreCompleto nuevo nombre del recepcionista
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}