import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        Scanner scanner = new Scanner(System.in);
        int opcion;

        biblioteca.cargarDatos();

        do {
            System.out.println("\nSISTEMA GESTIÓN DE BIBLIOTECA");
            System.out.println("\n1.Registrar libro");
            System.out.println("2.Registrar usuario");
            System.out.println("3.Prestar libro");
            System.out.println("4.Devolver libro");
            System.out.println("5.Listar librosS por género");
            System.out.println("6Listar libros por autor");
            System.out.println("7.Listar libros disponibles");
            System.out.println("8.Guardarr datos");
            System.out.println("9.Carggar datos");
            System.out.println("0.Salir");
            System.out.print("\nElige una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    biblioteca.registrarLibro(scanner);
                    break;
                case 2:
                    biblioteca.registrarUsuario(scanner);
                    break;
                case 3:
                    biblioteca.prestarLibro(scanner);
                    break;
                case 4:
                    biblioteca.devolverLibro(scanner);
                    break;
                case 5:
                    biblioteca.listarLibrosPorGenero(scanner);
                    break;
                case 6:
                    biblioteca.listarLibrosPorAutor(scanner);
                    break;
                case 7:
                    biblioteca.listarLibrosDisponibles();
                    break;
                case 8:
                    biblioteca.guardarDatos();
                    break;
                case 9:
                    biblioteca.cargarDatos();
                    break;
                case 0:
                    System.out.println("Gracias por usar el sistema");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } while (opcion != 0);

        scanner.close();
    }
}