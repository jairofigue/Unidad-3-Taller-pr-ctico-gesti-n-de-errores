
import java.util.*;

public class Main {

    private static GestorBiblioteca biblioteca = GestorBiblioteca.getInstancia();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("SISTEMA DE GESTION - BIBLIOTECA DIGITAL");
        System.out.println("=== PROYECTO UNIDAD 3 ===");

        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenu();
            try {
                int opcion = leerEntero("Seleccione una opcion: ");
                ejecutando = procesarOpcion(opcion);
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                scanner.nextLine();
            }
        }

        scanner.close();
        System.out.println("Gracias por usar el sistema!");
    }

    private static void mostrarMenu() {
        System.out.println("\n=== MENU PRINCIPAL ===");
        System.out.println("1. Buscar libros por categoria");
        System.out.println("2. Buscar libros por autor");
        System.out.println("3. Mostrar todos los libros");
        System.out.println("4. Realizar prestamo");
        System.out.println("5. Mostrar estadisticas");
        System.out.println("6. Probar notificaciones");
        System.out.println("7. Agregar nuevo libro");
        System.out.println("8. Agregar nuevo cliente");
        System.out.println("0. Salir");
    }

    private static boolean procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                buscarPorCategoria();
                break;
            case 2:
                buscarPorAutor();
                break;
            case 3:
                mostrarTodosLosLibros();
                break;
            case 4:
                realizarPrestamo();
                break;
            case 5:
                biblioteca.mostrarEstadisticas();
                break;
            case 6:
                probarNotificaciones();
                break;
            case 7:
                agregarNuevoLibro();
                break;
            case 8:
                agregarNuevoCliente();
                break;
            case 0:
                return false;
            default:
                System.out.println("Opcion no valida");
        }
        return true;
    }

    private static void buscarPorCategoria() {
        try {
            System.out.print("Ingrese categoria a buscar: ");
            String categoria = scanner.nextLine();

            List<Libro> resultados = biblioteca.buscarLibrosPorCategoria(categoria);

            if (resultados.isEmpty()) {
                System.out.println("No se encontraron libros en la categoria: " + categoria);
            } else {
                System.out.println("Libros encontrados en '" + categoria + "':");
                resultados.forEach(libro
                        -> System.out.println("  " + libro)
                );
            }
        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
    }

    private static void buscarPorAutor() {
        try {
            System.out.print("Ingrese autor a buscar: ");
            String autor = scanner.nextLine();

            List<Libro> resultados = biblioteca.buscarLibrosPorAutor(autor);

            if (resultados.isEmpty()) {
                System.out.println("No se encontraron libros del autor: " + autor);
            } else {
                System.out.println("Libros de '" + autor + "':");
                resultados.forEach(libro
                        -> System.out.println("  " + libro + " - "
                                + (libro.isDisponible() ? "Disponible" : "Prestado"))
                );
            }
        } catch (Exception e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
    }

    private static void mostrarTodosLosLibros() {
        try {
            List<Libro> todosLibros = biblioteca.obtenerTodosLosLibros();
            System.out.println("\n=== TODOS LOS LIBROS ===");
            todosLibros.forEach(libro
                    -> System.out.println("  " + libro + " - "
                            + (libro.isDisponible() ? "Disponible" : "Prestado"))
            );
        } catch (Exception e) {
            System.out.println("Error al obtener libros: " + e.getMessage());
        }
    }

    private static void realizarPrestamo() {
        try {
            System.out.println("\n=== REALIZAR PRESTAMO ===");

            System.out.println("Clientes disponibles:");
            biblioteca.obtenerTodosLosClientes().forEach(cliente
                    -> System.out.println("  " + cliente.getId() + " - " + cliente.getNombre())
            );

            System.out.print("ID del cliente: ");
            String clienteId = scanner.nextLine();

            System.out.println("Libros disponibles:");
            biblioteca.obtenerLibrosDisponibles().forEach(libro
                    -> System.out.println("  " + libro.getIsbn() + " - " + libro.getTitulo())
            );

            System.out.print("ISBN del libro: ");
            String libroIsbn = scanner.nextLine();

            boolean exito = biblioteca.realizarPrestamo(clienteId, libroIsbn);

            if (exito) {
                CreadorNotificacion creadorEmail = new CreadorNotificacionEmail();
                creadorEmail.enviarNotificacion("cliente@email.com",
                        "Su prestamo ha sido registrado exitosamente");
            }

        } catch (Exception e) {
            System.out.println("Error en el prestamo: " + e.getMessage());
        }
    }

    private static void probarNotificaciones() {
        try {
            System.out.println("\n=== PROBAR NOTIFICACIONES ===");

            CreadorNotificacion email = new CreadorNotificacionEmail();
            email.enviarNotificacion("usuario@email.com", "Recordatorio: Su libro debe ser devuelto pronto");

            CreadorNotificacion sms = new CreadorNotificacionSMS();
            sms.enviarNotificacion("+123456789", "Su reserva esta lista para recoger");

            System.out.println("Notificaciones enviadas correctamente");

        } catch (Exception e) {
            System.out.println("Error en notificaciones: " + e.getMessage());
        }
    }

    private static void agregarNuevoLibro() {
        try {
            System.out.println("\n=== AGREGAR NUEVO LIBRO ===");

            System.out.print("ISBN: ");
            String isbn = scanner.nextLine();

            System.out.print("Titulo: ");
            String titulo = scanner.nextLine();

            System.out.print("Autor: ");
            String autor = scanner.nextLine();

            System.out.print("Categoria: ");
            String categoria = scanner.nextLine();

            Libro nuevoLibro = new Libro(isbn, titulo, autor, categoria);
            biblioteca.agregarLibro(nuevoLibro);

        } catch (Exception e) {
            System.out.println("Error al agregar libro: " + e.getMessage());
        }
    }

    private static void agregarNuevoCliente() {
        try {
            System.out.println("\n=== AGREGAR NUEVO CLIENTE ===");

            System.out.print("ID del cliente: ");
            String id = scanner.nextLine();

            System.out.print("Nombre: ");
            String nombre = scanner.nextLine();

            System.out.print("Email: ");
            String email = scanner.nextLine();

            Cliente nuevoCliente = new Cliente(id, nombre, email);
            biblioteca.registrarCliente(nuevoCliente);

        } catch (Exception e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un numero entero valido");
                scanner.nextLine();
            }
        }
    }
}
