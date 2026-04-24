/**
 * Clase que representa un cliente del sistema.
 */
public class Cliente {

    // ATRIBUTOS
    private String dni;
    private String nombreCompleto;

    /**
     * Constructor de la clase Cliente.
     *
     * @param dni documento nacional de identidad del cliente
     * @param nombreCompleto nombre completo del cliente
     */
    public Cliente(String dni, String nombreCompleto) {
        this.dni = dni;
        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Muestra la información del cliente en una sola cadena.
     *
     * @return cadena con toda la información relevante
     */
    @Override
    public String toString() {
        return "\n========== DATOS DE CLIENTE ==========" +
            "\nNombre completo: " + nombreCompleto +
            "\nDNI:             " + dni +
            "\n=========================================";
    }

    /**
     * @return DNI del cliente
     */
    public String getDni() {
        return dni;
    }

    /**
     * @param dni nuevo DNI del cliente
     */
    public void setDni(String dni) {
        this.dni = dni;
    }

    /**
     * @return nombre completo del cliente
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * @param nombreCompleto nuevo nombre completo del cliente
     */
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
}