import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Biblioteca {
    private List<Libro> libros;
    private List<Usuario> usuarios;

    public Biblioteca() {
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    public void registrarLibro(Scanner scanner) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        System.out.print("Año de publicación: ");
        int anio = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Género: ");
        String genero = scanner.nextLine();

        Libro libro = new Libro(titulo, autor, anio, genero);
        libros.add(libro);
        System.out.println("Libro registrado: " + titulo);
    }

    public void registrarUsuario(Scanner scanner) {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("ID: ");
        String id = scanner.nextLine();

        Usuario usuario = new Usuario(nombre, id);
        usuarios.add(usuario);
        System.out.println("Usuario registrado: " + nombre);
    }

    private Libro buscarLibro(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null;
    }

    private Usuario buscarUsuario(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getId().equals(id)) {
                return usuario;
            }
        }
        return null;
    }

    public void prestarLibro(Scanner scanner) {
        System.out.print("ID del usuario: ");
        String idUsuario = scanner.nextLine();
        System.out.print("Título del libro: ");
        String tituloLibro = scanner.nextLine();

        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(tituloLibro);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }
        if (!libro.isDisponible()) {
            System.out.println("El libro ya está prestado.");
            return;
        }

        libro.setDisponible(false);
        usuario.prestarLibro(libro);
        System.out.println("Libro prestado: " + libro.getTitulo() + " a " + usuario.getNombre());
    }

    public void devolverLibro(Scanner scanner) {
        System.out.print("ID del usuario: ");
        String idUsuario = scanner.nextLine();
        System.out.print("Título del libro: ");
        String tituloLibro = scanner.nextLine();

        Usuario usuario = buscarUsuario(idUsuario);
        Libro libro = buscarLibro(tituloLibro);

        if (usuario == null) {
            System.out.println("Usuario no encontrado.");
            return;
        }
        if (libro == null) {
            System.out.println("Libro no encontrado.");
            return;
        }

        if (usuario.devolverLibro(libro)) {
            libro.setDisponible(true);
            System.out.println("Libro devuelto: " + libro.getTitulo());
        } else {
            System.out.println("Este usuario no tenía prestado ese libro.");
        }
    }

    public void listarLibrosPorGenero(Scanner scanner) {
        System.out.print("Género: ");
        String genero = scanner.nextLine();
        boolean encontrado = false;

        System.out.println("Libros del género '" + genero + "':");
        for (Libro libro : libros) {
            if (libro.getGenero().equalsIgnoreCase(genero)) {
                System.out.println(" - " + libro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron libros de ese género.");
        }
    }

    public void listarLibrosPorAutor(Scanner scanner) {
        System.out.print("Autor: ");
        String autor = scanner.nextLine();
        boolean encontrado = false;

        System.out.println("Libros de '" + autor + "':");
        for (Libro libro : libros) {
            if (libro.getAutor().equalsIgnoreCase(autor)) {
                System.out.println(" - " + libro);
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron libros de ese autor.");
        }
    }

    public void listarLibrosDisponibles() {
        boolean hayDisponibles = false;
        System.out.println("Libros disponibles:");

        for (Libro libro : libros) {
            if (libro.isDisponible()) {
                System.out.println(" - " + libro);
                hayDisponibles = true;
            }
        }

        if (!hayDisponibles) {
            System.out.println("No hay libros disponibles.");
        }
    }

    public void guardarDatos() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("data/biblioteca.txt"))) {
            writer.println("gitLIBROS");
            for (Libro libro : libros) {
                writer.println(libro.getTitulo() + "|" +
                        libro.getAutor() + "|" +
                        libro.getAnioPublicacion() + "|" +
                        libro.getGenero() + "|" +
                        libro.isDisponible());
            }

            writer.println("USUARIOS");
            for (Usuario usuario : usuarios) {
                writer.print(usuario.getNombre() + "|" + usuario.getId());
                for (Libro libro : usuario.getLibrosPrestados()) {
                    writer.print("|" + libro.getTitulo());
                }
                writer.println();
            }

            System.out.println("Datos guardados en 'data/biblioteca.txt'");
        } catch (IOException e) {
            System.out.println("Error al guardar: " + e.getMessage());
        }
    }

    public void cargarDatos() {
        File archivo = new File("data/biblioteca.txt");
        if (!archivo.exists()) {
            System.out.println("No se encontró archivo de datos.");
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            boolean leyendoLibros = false;
            boolean leyendoUsuarios = false;

            while ((linea = reader.readLine()) != null) {
                if (linea.equals("LIBROS")) {
                    leyendoLibros = true;
                    leyendoUsuarios = false;
                    continue;
                }
                if (linea.equals("USUARIOS")) {
                    leyendoLibros = false;
                    leyendoUsuarios = true;
                    continue;
                }

                if (leyendoLibros && !linea.trim().isEmpty()) {
                    String[] partes = linea.split("\\|");
                    if (partes.length == 5) {
                        Libro libro = new Libro(partes[0], partes[1],
                                Integer.parseInt(partes[2]), partes[3]);
                        libro.setDisponible(Boolean.parseBoolean(partes[4]));
                        libros.add(libro);
                    }
                }

                if (leyendoUsuarios && !linea.trim().isEmpty()) {
                    String[] partes = linea.split("\\|");
                    if (partes.length >= 2) {
                        Usuario usuario = new Usuario(partes[0], partes[1]);
                        for (int i = 2; i < partes.length; i++) {
                            Libro libro = buscarLibro(partes[i]);
                            if (libro != null) {
                                libro.setDisponible(false);
                                usuario.prestarLibro(libro);
                            }
                        }
                        usuarios.add(usuario);
                    }
                }
            }
            System.out.println("Datos cargados correctamente.");
        } catch (IOException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        }
    }
}