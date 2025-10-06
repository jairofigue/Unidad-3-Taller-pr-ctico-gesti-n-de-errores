
import java.util.*;

class Cliente extends Usuario {

    private int maxLibrosPrestados;
    private List<Libro> librosPrestados;

    public Cliente(String id, String nombre, String email) {
        super(id, nombre, email);
        this.maxLibrosPrestados = 5;
        this.librosPrestados = new ArrayList<>();
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Cliente: " + nombre + " | Email: " + email
                + " | Libros prestados: " + librosPrestados.size());
    }

    public boolean puedePrestar() {
        return librosPrestados.size() < maxLibrosPrestados;
    }

    public void agregarLibroPrestado(Libro libro) {
        librosPrestados.add(libro);
    }

    public void devolverLibro(Libro libro) {
        librosPrestados.remove(libro);
    }

    public List<Libro> getLibrosPrestados() {
        return librosPrestados;
    }
}
