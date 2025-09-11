import java.util.ArrayList;
import java.util.List;

public class Usuario {
    private String nombre;
    private String id;
    private List<Libro> librosPrestados;

    public Usuario(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
        this.librosPrestados = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public String getId() { return id; }
    public List<Libro> getLibrosPrestados() { return librosPrestados; }

    public void prestarLibro(Libro libro) {
        librosPrestados.add(libro);
    }

    public boolean devolverLibro(Libro libro) {
        return librosPrestados.remove(libro);
    }

    @Override
    public String toString() {
        return nombre + " (ID: " + id + ") - Libros prestados: " + librosPrestados.size();
    }
}