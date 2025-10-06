
import java.util.*;
import java.util.stream.*;

class GestorBiblioteca {

    private static GestorBiblioteca instancia;
    private List<Libro> libros;
    private List<Cliente> clientes;
    private List<Prestamo> prestamos;
    private int contadorPrestamos;

    private GestorBiblioteca() {
        libros = new ArrayList<>();
        clientes = new ArrayList<>();
        prestamos = new ArrayList<>();
        contadorPrestamos = 1;
        inicializarDatos();
    }

    public static GestorBiblioteca getInstancia() {
        if (instancia == null) {
            instancia = new GestorBiblioteca();
        }
        return instancia;
    }

    private void inicializarDatos() {
        libros.add(new Libro("001", "Cien años de soledad", "Gabriel García Márquez", "Novela"));
        libros.add(new Libro("002", "1984", "George Orwell", "Ciencia Ficción"));
        libros.add(new Libro("003", "El Quijote", "Miguel de Cervantes", "Clásico"));
        libros.add(new Libro("004", "Harry Potter", "J.K. Rowling", "Fantasía"));

        clientes.add(new Cliente("C001", "Ana García", "ana@email.com"));
        clientes.add(new Cliente("C002", "Carlos López", "carlos@email.com"));
    }

    public void agregarLibro(Libro libro) {
        libros.add(libro);
        System.out.println("Libro agregado: " + libro.getTitulo());
    }

    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente registrado: " + cliente.getNombre());
    }

    public List<Libro> buscarLibrosPorCategoria(String categoria) {
        return libros.stream()
                .filter(libro -> libro.getCategoria().equalsIgnoreCase(categoria))
                .filter(Libro::isDisponible)
                .collect(Collectors.toList());
    }

    public List<Libro> buscarLibrosPorAutor(String autor) {
        return libros.stream()
                .filter(libro -> libro.getAutor().toLowerCase().contains(autor.toLowerCase()))
                .collect(Collectors.toList());
    }

    public List<String> obtenerTodosLosTitulos() {
        return libros.stream()
                .map(Libro::getTitulo)
                .sorted()
                .collect(Collectors.toList());
    }

    public Map<String, Long> contarLibrosPorCategoria() {
        return libros.stream()
                .collect(Collectors.groupingBy(
                        Libro::getCategoria,
                        Collectors.counting()
                ));
    }

    public List<Libro> obtenerTodosLosLibros() {
        return new ArrayList<>(libros);
    }

    public List<Libro> obtenerLibrosDisponibles() {
        return libros.stream()
                .filter(Libro::isDisponible)
                .collect(Collectors.toList());
    }

    public List<Cliente> obtenerTodosLosClientes() {
        return new ArrayList<>(clientes);
    }

    public boolean realizarPrestamo(String clienteId, String libroIsbn) {
        try {
            Cliente cliente = clientes.stream()
                    .filter(c -> c.getId().equals(clienteId))
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Cliente no encontrado"));

            Libro libro = libros.stream()
                    .filter(l -> l.getIsbn().equals(libroIsbn) && l.isDisponible())
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException("Libro no disponible o no encontrado"));

            if (!cliente.puedePrestar()) {
                throw new IllegalStateException("Cliente ha alcanzado el limite de prestamos");
            }

            Prestamo prestamo = new Prestamo("P" + contadorPrestamos++, cliente, libro);
            prestamos.add(prestamo);

            System.out.println("Prestamo realizado: " + libro.getTitulo() + " a " + cliente.getNombre());
            return true;

        } catch (Exception e) {
            System.out.println("Error en prestamo: " + e.getMessage());
            return false;
        }
    }

    public void mostrarEstadisticas() {
        System.out.println("\n=== ESTADISTICAS DE LA BIBLIOTECA ===");
        System.out.println("Total de libros: " + libros.size());
        System.out.println("Total de clientes: " + clientes.size());
        System.out.println("Prestamos activos: " + prestamos.size());

        System.out.println("\nLibros por categoria:");
        contarLibrosPorCategoria().forEach((categoria, cantidad)
                -> System.out.println("  " + categoria + ": " + cantidad + " libros")
        );

        System.out.println("\nClientes con prestamos:");
        long clientesConPrestamos = clientes.stream()
                .filter(cliente -> !cliente.getLibrosPrestados().isEmpty())
                .count();

        if (clientesConPrestamos == 0) {
            System.out.println("  Ningun cliente tiene prestamos activos");
        } else {
            clientes.stream()
                    .filter(cliente -> !cliente.getLibrosPrestados().isEmpty())
                    .forEach(Cliente::mostrarInformacion);
        }
    }
}
