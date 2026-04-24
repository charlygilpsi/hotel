import java.time.LocalDate;

public class HotelController {

    /**
     * Crea una reserva y marca la habitación como ocupada.
     */
    public Reserva crearReserva(Cliente cliente, Habitacion habitacion, Front front, LocalDate inicio, LocalDate fin) {
        habitacion.setOcupada(true);
        
        return new Reserva(cliente, habitacion, front, inicio, fin);
    }

    /**
     * Realiza el check-out de una reserva.
     */
    public void checkOut(Reserva reserva) {
        Habitacion h = reserva.getHabitacion();
        h.setOcupada(false);
        h.setHabilitada(false);
    }

    /**
     * Habilita una habitación.
     */
    public void habilitarHabitacion(Habitacion habitacion) {
        habitacion.setHabilitada(true);
    }
}
