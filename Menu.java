import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;

public class Menu {

    private HotelController controller;
    private ArrayList<Cliente> clientes;
    private ArrayList<Habitacion> habitaciones;
    private ArrayList<Reserva> reservas;
    private ArrayList<String> tiposDeHabitacion;
    private ArrayList<String> tiposDeCama;
    private ArrayList<String> tiposDeVista;
    private Front recepcionista;

    public Menu() {
        controller = new HotelController();

        clientes = new ArrayList<>();
        habitaciones = new ArrayList<>();
        reservas = new ArrayList<>();
        tiposDeHabitacion = new ArrayList<>();
        tiposDeCama = new ArrayList<>();
        tiposDeVista = new ArrayList<>();

        tiposDeHabitacion.add("Sencilla");
        tiposDeHabitacion.add("Doble");
        tiposDeHabitacion.add("Suite");

        tiposDeCama.add("Individual");
        tiposDeCama.add("Doble");
        tiposDeCama.add("Matrimonio");
        tiposDeCama.add("King Size");

        tiposDeVista.add("Interior");
        tiposDeVista.add("Mar");
        tiposDeVista.add("Montaña");
        tiposDeVista.add("Jardín");
        tiposDeVista.add("Piscina");
        tiposDeVista.add("Ciudad");

        recepcionista = new Front(1, "Ana Recepción");
    }

    // Controller
    public void iniciar() {
        int opcion;

        do {
            mostrarMenu();
            opcion = PedirDatos.pedirEntero("\nIntroduzca el número de la opción deseada: ");

            switch (opcion) {
                case 1 -> crearCliente();
                case 2 -> crearHabitacion();
                case 3 -> crearReserva();
                case 4 -> mostrarReservas();
                case 5 -> habilitarHabitacion();
                case 6 -> checkOut();
                case 7 -> System.out.println("\nFIN DEL PROGRAMA\n");
                default -> System.out.println("\nERROR: Opción inválida.");
            }

        } while (opcion != 7);
    }

    // Controller
    private Habitacion elegirTipoDeHabitacion(int opcion) {
        return switch (opcion) {
            case 1 -> new Sencilla();
            case 2 -> new Doble();
            case 3 -> new Suite();
            default -> null;
        };
    }

    // Controller
    private Habitacion.TipoCama elegirTipoDeCama(int opcion) {
        return switch (opcion) {
            case 1 -> Habitacion.TipoCama.INDIVIDUAL;
            case 2 -> Habitacion.TipoCama.DOBLE;
            case 3 -> Habitacion.TipoCama.MATRIMONIAL;
            case 4 -> Habitacion.TipoCama.KINGSIZE;
            default -> throw new IllegalArgumentException("Opción no válida");
        };
    }

    // Controller
    private Habitacion.TipoVista elegirTipoDeVista(int opcion) {
        return switch (opcion) {
            case 1 -> Habitacion.TipoVista.INTERIOR;
            case 2 -> Habitacion.TipoVista.MAR;
            case 3 -> Habitacion.TipoVista.MONTAÑA;
            case 4 -> Habitacion.TipoVista.JARDIN;
            case 5 -> Habitacion.TipoVista.PISCINA;
            case 6 -> Habitacion.TipoVista.CIUDAD;
            default -> throw new IllegalArgumentException("Opción no válida");
        };
    }

    // Controller
    private ArrayList<Habitacion> obtenerNoHabilitadas() {
        ArrayList<Habitacion> noHabilitadas = new ArrayList<>();

        for (int i=0; i<habitaciones.size(); i++) {
            if (!habitaciones.get(i).isHabilitada()) {
                noHabilitadas.add(habitaciones.get(i));
            }
        }

        return noHabilitadas;
    }

    // Controller
    private ArrayList<Habitacion> obtenerDisponibles() {
        ArrayList<Habitacion> disponibles = new ArrayList<>();

        for (int i=0; i<habitaciones.size(); i++) {
            if (!habitaciones.get(i).isOcupada()) {
                disponibles.add(habitaciones.get(i));
            }
        }

        return disponibles;
    }

    // Vista
    private void mostrarNoHabilitadas(ArrayList<Habitacion> noHabilitadas) {
        System.out.println("\n--- LISTA DE HABITACIONES ---\n");
        for (int i=1; i<=noHabilitadas.size(); i++) {
            if (!noHabilitadas.get(i - 1).isHabilitada()) {
                System.out.println("Habitación " + noHabilitadas.get(i - 1).getNumero());
            }
        }
    }

    // Controller
    private void habilitarHabitacion() {
        ArrayList<Habitacion> noHabilitadas = obtenerNoHabilitadas();

        noHabilitadas.sort(Comparator.comparingInt(Habitacion::getNumero));
        mostrarNoHabilitadas(noHabilitadas);

        int numeroHabitacion = pedirNumeroDeHabitacionNoHabilitada();

        for (int i=1; i<=noHabilitadas.size(); i++) {
            if (noHabilitadas.get(i - 1).getNumero() == numeroHabitacion) {
                noHabilitadas.get(i - 1).setHabilitada(true);
            }
        }
    }

    // Vista
    private int pedirNumeroDeHabitacionNoHabilitada() {
        int numeroHabitacion = PedirDatos.pedirEntero("\nIntroduzca el número de la habitación a habilitar: ");

        while (!yaExisteEseNumeroDeHabitacion(numeroHabitacion)) {
            System.out.println("\nERROR: No existe ninguna habitación con el número " + numeroHabitacion + ".");
            numeroHabitacion = PedirDatos.pedirEntero("\nIntroduzca el número de la habitación a habilitar: ");
        }

        return numeroHabitacion;
    }

    // Vista
    private void mostrarMenu() {
        System.out.println("\n--- HOTEL ---");
        System.out.println("1. Crear cliente");
        System.out.println("2. Crear habitación");
        System.out.println("3. Crear reserva");
        System.out.println("4. Ver reservas");
        System.out.println("5. Habilitar habitación");
        System.out.println("6. Check-out");
        System.out.println("7. Salir");
    }

    // Vista
    private void mostrarTiposDeHabitacion() {
        System.out.println("\n---- TIPOS DE HABITACIÓN ----");
        for (int i=1; i<=tiposDeHabitacion.size(); i++) {
            System.out.println(i + ". " + tiposDeHabitacion.get(i - 1));
        }
    }

    // Vista
    private void mostrarTiposDeCama() {
        System.out.println("\n--- Tipos de Cama ---");
        for (int i=1; i<=tiposDeCama.size(); i++) {
            System.out.println(i + ". " + tiposDeCama.get(i - 1));
        }
    }

    // Vista
    private void mostrarTiposDeVista() {
        System.out.println("\n--- Tipos de Vista ---");
        for (int i=1; i<=tiposDeVista.size(); i++) {
            System.out.println(i + ". " + tiposDeVista.get(i - 1));
        }
    }

    // Controller
    private void crearCliente() {
        // System.out.println("\n---- NUEVO CLIENTE ----");
        // String dni = PedirDatos.pedirTexto("DNI: ");
        // String nombre = PedirDatos.pedirTexto("Nombre: ");

        // clientes.add(new Cliente(dni, nombre));

        // System.out.println("\nCliente creado con éxito.");
    }

    // Vista
    private int preguntarPorTipo(String pregunta, String tipo) {
        int maximo = obtenerMaximo(tipo);

        int respuesta = PedirDatos.pedirEntero("\n" + pregunta);

        while (!Utils.esValorValidoDentroDelRango(respuesta, maximo)) {
            System.out.println("\nERROR: Introduce un número del 1 al " + maximo + ".");
            //mostrarTiposDeHabitacion();
            respuesta = PedirDatos.pedirEntero("\n" + pregunta);
        }

        return respuesta;
    }

    // Controller
    private int obtenerMaximo(String tipo) {
        int maximo = 0;

        if (tipo.equalsIgnoreCase("cama")) {
            maximo = tiposDeCama.size();
        }
        else if (tipo.equalsIgnoreCase("vistas")) {
            maximo = tiposDeVista.size();
        }
        else if (tipo.equalsIgnoreCase("habitacion")) {
            maximo = tiposDeHabitacion.size();
        }

        return maximo;
    }

    // Vista
    private int preguntarNumeroDeHabitacion() {
        int numero = PedirDatos.pedirEntero("\nNúmero habitación: ");
        while (numero <= 0) {
            System.out.println("\nERROR: Introduce un número superior a 0.\n");
            numero = PedirDatos.pedirEntero("Número habitación: ");
        }

        return numero;
    }

    // Vista
    private double preguntarPrecioDeHabitacion() {
        double precio = PedirDatos.pedirDecimal("\nPrecio base: ");
        while (precio <= 0) {
            System.out.println("\nERROR: Introduce un número superior a 0.\n");
            precio = PedirDatos.pedirDecimal("Precio base: ");
        }

        return precio;
    }

    // Vista
    private String preguntaDeSiOno(String pregunta) {
        String respuesta = PedirDatos.pedirTexto("\n" + pregunta + " (sí/no)");
            
        while (!Utils.validarSiONo(respuesta)) {
            System.out.println("\nERROR: Introduce sí o no.");
            respuesta = PedirDatos.pedirTexto("\n" + pregunta + " (sí/no)");
        }

        return respuesta;
    }

    // Controller
    private boolean yaExisteEseNumeroDeHabitacion(int numero) {
        boolean existe = false;

        for (int i=0; i<habitaciones.size(); i++) {
            if (habitaciones.get(i).getNumero() == numero) {
                existe = true;
                return existe;
            }
        }

        return existe;
    }

    // Controller
    private void gestionarDetallesSegunTipoDeHabitacion(Habitacion habitacion) {
        if (habitacion instanceof Sencilla sencilla) {
            detallesSencilla(sencilla);
        }

        else if (habitacion instanceof Doble doble) {
            detallesDoble(doble);
        }

        else if (habitacion instanceof Suite suite) {
            detallesSuite(suite);
        }
    }

    // Vista
    private void detallesSencilla (Sencilla habitacion) {
        String cadenaHumedades = preguntaDeSiOno("¿Con humedades?");
        String cadenaCucarahcas = preguntaDeSiOno("¿Con cucarachas?");

        boolean booleanoHumedades = Utils.parsearSiONoABooleano(cadenaHumedades);
        boolean booleanoCucarachas = Utils.parsearSiONoABooleano(cadenaCucarahcas);

        habitacion.setHumedades(booleanoHumedades);
        habitacion.setCucarachas(booleanoCucarachas);
    }

    // Vista
    private void detallesDoble (Doble habitacion) {
        String cadenaServicioCuna = preguntaDeSiOno("¿Con servicio de cuna?");
        String cadenaTelevision = preguntaDeSiOno("¿Con televisión?");

        boolean booleanoServicioCuna = Utils.parsearSiONoABooleano(cadenaServicioCuna);
        boolean booleanoTelevision = Utils.parsearSiONoABooleano(cadenaTelevision);

        habitacion.setServicioCuna(booleanoServicioCuna);
        habitacion.setTelevision(booleanoTelevision);
    }

    // Vista
    private void detallesSuite (Suite habitacion) {
        String cadenaMinibar = preguntaDeSiOno("¿Minibar?");
        String cadenaJacuzzi = preguntaDeSiOno("¿Con jacuzzi?");

        boolean booleanoMinibar = Utils.parsearSiONoABooleano(cadenaMinibar);
        boolean booleanoJacuzzi = Utils.parsearSiONoABooleano(cadenaJacuzzi);

        habitacion.setMinibar(booleanoMinibar);
        habitacion.setJacuzzi(booleanoJacuzzi);
    }

    // Controller
    private void crearHabitacion() {
        System.out.println("\n---- NUEVA HABITACIÓN ----");

        mostrarTiposDeHabitacion();
        int claseDeHabitacion = preguntarPorTipo("Introduce el número del tipo de habitación deseada: ", "habitacion");
        Habitacion habitacion = elegirTipoDeHabitacion(claseDeHabitacion);

        gestionarDetallesSegunTipoDeHabitacion(habitacion);

        int numero = preguntarNumeroDeHabitacion();
        while (yaExisteEseNumeroDeHabitacion(numero)) {
            System.out.println("ERROR: Ese número de habitación ya existe. Elija otro.");
            numero = preguntarNumeroDeHabitacion();
        }

        double precio = preguntarPrecioDeHabitacion();

        mostrarTiposDeCama();
        int numeroCama = preguntarPorTipo("Introduce el número de la cama deseada: ", "cama");
        Habitacion.TipoCama tipoDeCama = elegirTipoDeCama(numeroCama);

        mostrarTiposDeVista();
        int numeroVista = preguntarPorTipo("Introduce el número de la vista deseada: ", "vistas");
        Habitacion.TipoVista tipoDeVista = elegirTipoDeVista(numeroVista);

        String cadenaBanyoPrivado = preguntaDeSiOno("¿Baño privado?");
        boolean banyoPrivado = Utils.parsearSiONoABooleano(cadenaBanyoPrivado);

        habitacion.setNumero(numero);
        habitacion.setPrecioBase(precio);
        habitacion.setCama(tipoDeCama);
        habitacion.setVistas(tipoDeVista);
        habitacion.setBanyoPrivado(banyoPrivado);
        habitaciones.add(habitacion);

        System.out.println("\nHabitación creada con éxito.");
        System.out.println(habitacion.toString() + "\n");
    }

    // Controller
    private void crearReserva() {
        if (clientes.isEmpty() || habitaciones.isEmpty()) {
            System.out.println("Faltan clientes o habitaciones.");
            return;
        }

        Cliente c = clientes.get(0);
        Habitacion h = habitaciones.get(0);

        Reserva r = controller.crearReserva(
                c,
                h,
                recepcionista,
                LocalDate.now(),
                LocalDate.now().plusDays(3)
        );

        reservas.add(r);

        System.out.println("Reserva creada.");
    }

    // Vista
    private void mostrarReservas() {

        for (Reserva r : reservas) {
            System.out.println(
                    r.getCliente().getNombreCompleto()
                    + " -> Habitación "
                    + r.getHabitacion().getNumero()
            );
        }
    }

    private void checkOut() {

        // if (reservas.isEmpty()) {
        //     System.out.println("No hay reservas.");
        //     return;
        // }

        // controller.checkOut(reservas.get(0));
        // reservas.remove(0);

        // System.out.println("Check-out realizado.");
    }

    public static void main(String[] args) {
        Menu menu = new Menu();

        menu.iniciar();
    }
}