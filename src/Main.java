import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaReproduccion playlist = new ListaReproduccion();
        int opcion;

        do {
            System.out.println("\n===== GESTOR DE PLAYLIST MUSICAL =====");
            System.out.println("1. Agregar al inicio (Reproducir siguiente)");
            System.out.println("2. Agregar al final (Agregar a la cola)");
            System.out.println("3. Insertar después de una canción (por título)");
            System.out.println("4. Insertar en posición específica");
            System.out.println("5. Buscar por título o artista");
            System.out.println("6. Eliminar por ID");
            System.out.println("7. Eliminar por título");
            System.out.println("8. Avanzar a la siguiente canción");
            System.out.println("9. Mostrar playlist y duración total");
            System.out.println("10. Ejecutar suite de pruebas");
            System.out.println("0. Salir");
            System.out.print("Elige una opción: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingresa un número válido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar salto de línea

            switch (opcion) {
                case 1 -> {
                    Cancion c = leerCancion(scanner);
                    playlist.agregarAlInicio(c);
                    System.out.println("Canción agregada al inicio.");
                }
                case 2 -> {
                    Cancion c = leerCancion(scanner);
                    playlist.agregarAlFinal(c);
                    System.out.println("Canción agregada al final.");
                }
                case 3 -> {
                    System.out.print("Título de referencia: ");
                    String ref = scanner.nextLine();
                    Cancion c = leerCancion(scanner);
                    if (playlist.insertarDespuesDeTitulo(ref, c)) {
                        System.out.println("Canción insertada después de \"" + ref + "\".");
                    } else {
                        System.out.println("No se encontró la canción de referencia.");
                    }
                }
                case 4 -> {
                    int pos = leerEntero(scanner, "Posición (iniciando en 1): ");
                    Cancion c = leerCancion(scanner);
                    if (playlist.insertarEnPosicion(pos, c)) {
                        System.out.println("Canción insertada en la posición " + pos + ".");
                    } else {
                        System.out.println("Posición fuera de rango.");
                    }
                }
                case 5 -> {
                    System.out.print("Buscar título o artista: ");
                    String criterio = scanner.nextLine();
                    List<String> hallazgos = playlist.buscar(criterio);
                    if (hallazgos.isEmpty()) {
                        System.out.println("Sin coincidencias para: " + criterio);
                    } else {
                        hallazgos.forEach(System.out::println);
                    }
                }
                case 6 -> {
                    int id = leerEntero(scanner, "ID a eliminar: ");
                    System.out.println(playlist.eliminarPorId(id)
                            ? "Canción eliminada." : "No se encontró el ID.");
                }
                case 7 -> {
                    System.out.print("Título a eliminar: ");
                    String titulo = scanner.nextLine();
                    System.out.println(playlist.eliminarPorTitulo(titulo)
                            ? "Canción eliminada." : "No se encontró el título.");
                }
                case 8 -> System.out.println(playlist.avanzarSiguienteCancion());
                case 9 -> playlist.mostrarPlaylist();
                case 10 -> ejecutarPruebas();
                case 0 -> System.out.println("Cerrando gestor de playlist...");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    private static Cancion leerCancion(Scanner scanner) {
        int id = leerEntero(scanner, "ID: ");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        int duracion = leerEnteroPositivo(scanner, "Duración en segundos: ");
        return new Cancion(id, titulo, artista, duracion);
    }

    /**
     * Lee un número entero del teclado. Si el usuario escribe letras,
     * no se rompe el programa: vuelve a pedir el número.
     * Es la misma idea que ya usas para leer la opción del menú,
     * pero como método reutilizable para no repetir el while en cada caso.
     */
    private static int leerEntero(Scanner scanner, String mensaje) {
        System.out.print(mensaje);
        while (!scanner.hasNextInt()) {
            System.out.print("Ingresa un número válido: ");
            scanner.next(); // descarta lo que no era número
        }
        int valor = scanner.nextInt();
        scanner.nextLine(); // limpiar salto de línea
        return valor;
    }

    /**
     * Como leerEntero, pero además exige que el número sea mayor a 0.
     * Sin esto, una duración de 0 o negativa haría que el constructor
     * de Cancion lanzara IllegalArgumentException y el programa se cerrara.
     */
    private static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        int valor;
        do {
            valor = leerEntero(scanner, mensaje);
            if (valor <= 0) {
                System.out.println("Debe ser mayor a 0, intenta de nuevo.");
            }
        } while (valor <= 0);
        return valor;
    }

    private static void ejecutarPruebas() {
        System.out.println("\n=== EJECUTANDO CASOS DE PRUEBA ===");
        ListaReproduccion test = new ListaReproduccion();

        // CP1: Lista vacía
        System.out.println("CP1 - Eliminar en vacía: " + !test.eliminarPorId(1));
        System.out.println("CP1 - Avanzar en vacía: " + test.avanzarSiguienteCancion());

        // CP2: Inserción al inicio, final y entre nodos
        test.agregarAlFinal(new Cancion(1, "Luz de Luna", "Sol", 180));
        test.agregarAlInicio(new Cancion(2, "Amanecer", "Luna", 210));
        test.insertarDespuesDeTitulo("Amanecer", new Cancion(3, "Brisa", "Sol", 150));
        test.mostrarPlaylist();

        // CP3: Búsqueda por artista y título
        System.out.println("CP3 - Búsqueda 'Sol': " + test.buscar("Sol"));

        // CP4: Avance de reproducción
        System.out.println("CP4 - " + test.avanzarSiguienteCancion());
        System.out.println("CP4 - " + test.avanzarSiguienteCancion());

        // CP5: Eliminación de cabeza, centro y cola
        System.out.println("CP5 - Eliminar cabeza (ID 2): " + test.eliminarPorId(2));
        System.out.println("CP5 - Eliminar cola (ID 1): " + test.eliminarPorId(1));
        test.mostrarPlaylist();

        // CP6: Eliminación del único elemento restante
        System.out.println("CP6 - Eliminar único elemento (ID 3): " + test.eliminarPorId(3));
        System.out.println("CP6 - ¿Está vacía ahora?: " + test.estaVacia());
    }
}