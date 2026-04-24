import java.util.Scanner;

/**
 * Clase encargada de pedir datos al usuario por consola.
 */
public class PedirDatos {

    private static final Scanner entrada = new Scanner(System.in);

    /**
     * Input de entrada para Strings.
     * 
     * @param msg mensaje que se va a mostrar al usuario para pedir el dato
     * @return String introducida por el usuario
     */
    public static String pedirTexto(String msg) {
        System.out.print(msg);
        return entrada.nextLine();
    }

    /**
     * Bucle para pedir un entero al usuario.
     * Controla que el usuario introduzca un entero.
     * El bucle no finaliza hasta que el valor introducido no es válido.
     * 
     * @param msg mensaje que se va a mostrar al usuario para pedir el dato
     * @return int introducido por el usuario
     */
    public static int pedirEntero(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Integer.parseInt(entrada.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("\nERROR: introduce un número entero válido.");
            }
        }
    }

    /**
     * Input de entrada para double.
     * 
     * @param msg mensaje que se va a mostrar al usuario para pedir el dato
     * @return double introducido por el usuario
     */
    public static double pedirDecimal(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                return Double.parseDouble(entrada.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("\nERROR: introduce un número decimal válido.");
            }
        }
    }
}
