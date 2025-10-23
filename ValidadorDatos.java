package CRUD;
import java.util.Scanner;

public class ValidadorDatos {

    private static final Scanner scanner = new Scanner(System.in);

    // Valida texto no vacío
    public static String leerTexto(String mensaje) {
        String entrada;
        do {
            System.out.print(mensaje);
            entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("El texto no puede estar vacio. Intentelo de nuevo.");
            }
        } while (entrada.isEmpty());
        return entrada;
    }

    // Valida número entero
    public static int leerEntero(String mensaje) {
        int numero;
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                numero = Integer.parseInt(entrada);
                return numero;
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un numero entero valido.");
            }
        }
    }
    // Valida opción dentro de un rango
    public static int leerOpcion(String mensaje, int min, int max) {
        int opcion;
        do {
            opcion = leerEntero(mensaje);
            if (opcion >= min && opcion <= max) {
                return opcion;
            }
            System.out.println("Opción fuera de rango. Debe estar entre " + min + " y " + max + ".");
        } while (true);
    }
    public static String leerEmail(String mensaje) {
        String patronEmail = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";
        String entrada;
        do {
            System.out.print(mensaje);
            entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                System.out.println("El texto no puede estar vacio. Intentelo de nuevo.");
            }
            if(!entrada.matches(patronEmail)){
                System.out.println("Ingrese un formato de email valido.");
            }
        } while (entrada.isEmpty()||!entrada.matches(patronEmail));
        return entrada;
    }
}

