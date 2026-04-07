import java.io.*;        // ObjectOutputStream / ObjectInputStream
import java.nio.file.*;  // Paths y Files
import java.util.*;      // List y ArrayList

public class Main {

    // Fichero binario donde guardar/leer la lista serializada
    private static final Path FICHERO = Paths.get("personas.dat");

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Persona> personas = leerPersonasPorConsola(sc, 4);
            serializarPersonas(personas, FICHERO);
            List<Persona> personasLeidas = deserializarPersonas(FICHERO);
            imprimirPersonas(personasLeidas);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error durante la serializacion/deserializacion: " + e.getMessage());
        }
    }

    private static ArrayList<Persona> leerPersonasPorConsola(Scanner sc, int cantidad) {
        ArrayList<Persona> personas = new ArrayList<>();
        System.out.println("Introduce el nombre y la edad de " + cantidad + " personas:");

        for (int i = 1; i <= cantidad; i++) {
            System.out.println(i + "-");
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();

            int edad;
            while (true) {
                System.out.print("Edad: ");
                String edadTexto = sc.nextLine().trim();
                try {
                    edad = Integer.parseInt(edadTexto);
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Edad no valida. Introduce un numero entero.");
                }
            }

            personas.add(new Persona(nombre, edad));
        }

        return personas;
    }

    private static void serializarPersonas(List<Persona> personas, Path fichero) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(fichero))) {
            oos.writeObject(personas);
        }
    }

    @SuppressWarnings("unchecked")
    private static List<Persona> deserializarPersonas(Path fichero) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(fichero))) {
            return (List<Persona>) ois.readObject();
        }
    }

    private static void imprimirPersonas(List<Persona> personas) {
        System.out.println("\nPersonas deserializadas:");
        for (Persona persona : personas) {
            System.out.println(persona);
        }
    }
}