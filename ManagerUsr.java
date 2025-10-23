package CRUD;
import java.util.ArrayList;
import java.util.Scanner;

public class ManagerUsr {
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void crearUsuario(ArrayList<Usuario> usuarios) {
        String nombre = ValidadorDatos.leerTexto("Ingrese nombre de Usuario: ");
        String email = ValidadorDatos.leerEmail("Ingrese un email valido: ");
        Usuario nuevoUsuario = new Usuario(nombre, email);
        usuarios.add(nuevoUsuario);
        System.out.println("Articulo creado: " + nuevoUsuario);
    }
    public static Usuario buscarPorEmail(ArrayList<Usuario> usuarios,String emailBuscado) {
        System.out.println("Buscando usuario...");
        for (Usuario usr : usuarios) {
            if (usr.getEmail().toLowerCase().contains(emailBuscado)) {
                return usr;
            }
        }
        System.out.println("No se encontro ningun usuario.");
        return null;
    }

    public static void modificarUsuario(ArrayList<Usuario> usuarios) {
        String emailBuscado = ValidadorDatos.leerEmail("Ingrese el email del usuario que desea modificar: ");
        Usuario usuarioEncontrado = buscarPorEmail(usuarios,emailBuscado);
        if (usuarioEncontrado == null) {
            System.out.println("No se encontro ningun usuario con ese nombre.");
            return;
        }
        int opcion;
        do {
            System.out.println("\nUsuario actual:");
            System.out.println(usuarioEncontrado);
            System.out.println("\nSeleccione que desea modificar:");
            System.out.println("1. Nombre");
            System.out.println("2. Email");
            System.out.println("3. Salir de modificacion");
            System.out.print("Opción: ");
            //aplicar validacion,pero no se repite el menu ya que no tiene un ciclo do while
            opcion = ValidadorDatos.leerEntero("");
            switch (opcion) {
                case 1:
                    String nuevoNombre = ValidadorDatos.leerTexto("Ingrese nuevo nombre: ");
                    usuarioEncontrado.setNombre(nuevoNombre);
                    break;
                case 2:
                    String nuevoEmail = ValidadorDatos.leerEmail("Ingrese nuevo Email: ");
                    usuarioEncontrado.setEmail(nuevoEmail);
                    break;
                case 3:
                    System.out.println("Modificacion finalizada.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 3);
    }
    //podria crear una funcion que busque por id asi lo reutilizo

    public static void eliminarUsuario(ArrayList<Usuario> usuarios) {
        String emailBuscado = ValidadorDatos.leerEmail("Ingrese el email de usuario que desea eliminar: ");
        Usuario usuarioAEliminar = buscarPorEmail(usuarios,emailBuscado);
        for (Usuario usr : usuarios) {
            if (usr.getEmail() == emailBuscado) {
                usuarioAEliminar = usr;
                break;
            }
        }
        if (usuarioAEliminar == null) {
            System.out.println("No se encontro ningun usuario con ese email.");
            return;
        }

        System.out.println("Usuario encontrado:");
        System.out.println(usuarioAEliminar);
        System.out.print("¿desea eliminarlo? (s/n): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("s")) {
            usuarios.remove(usuarioAEliminar);
            System.out.println("Usuario eliminado con éxito.");
        } else{
            System.out.println("Eliminacion cancelada.");
        }
    }
}
