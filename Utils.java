import java.time.LocalDate;

public class Utils {

    /**
     * Valida que una fecha de fin sea posterior a la de inicio.
     * 
     * @param inicio fecha de inicio
     * @param fin fecha de fin
     * @return true si son válidas y false si no
     */
    public static boolean fechasValidas(LocalDate inicio, LocalDate fin) {
        return inicio != null && fin != null && fin.isAfter(inicio);
    }

    /**
     * Valida que una habitación esté disponible.
     * 
     * @param h objeto tipo Habitacion
     * @return true si la habitacion está disponible y false si no
     */
    public static boolean habitacionDisponible(Habitacion h) {
        return h != null && !h.isOcupada() && h.isHabilitada();
    }

    /**
     * Comprueba que el precio sea positivo.
     * 
     * @param precio precio de la habitación
     * @return true si el precio es válido y false si no
     */
    public static boolean precioValido(double precio) {
        return precio > 0;
    }

    /**
     * Valida que el entero introducido sea un valor positivo dentro del rango.
     * 
     * @param valor valor introducido por el usuario
     * @param maximo máximo para hacer la comparación con el valor introducido
     * @return
     */
    public static boolean esValorValidoDentroDelRango(int valor, int maximo) {
        return valor > 0 && valor <= maximo;
    }

    /**
     * Valida que la cadena introducida sea sí, no o equivalentes.
     * 
     * @param valor cadena introducida por el usuario
     * @return true si la cadena es válida y false si no
     */
    public static boolean validarSiONo(String valor) {
        return valor.equalsIgnoreCase("si") || valor.equalsIgnoreCase("sí") || valor.equalsIgnoreCase("s") || valor.equalsIgnoreCase("no") || valor.equalsIgnoreCase("n");
    }

    /**
     * Parsea sí a true y no a false.
     * 
     * @param valor cadena introducida por el usuario (sí, no o equivalentes)
     * @return true si la cadena es sí y false si es no
     */
    public static boolean parsearSiONoABooleano(String valor) {
        return valor.equalsIgnoreCase("si") || valor.equalsIgnoreCase("sí") || valor.equalsIgnoreCase("s");
    }
}
