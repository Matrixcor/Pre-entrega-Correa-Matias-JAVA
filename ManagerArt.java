package CRUD;
import java.util.ArrayList;
import java.util.Scanner;

public class ManagerArt {

    private static Scanner scanner = new Scanner(System.in);
    
    public static Articulo crearArticulo(ArrayList<Categoria> categorias) {
        String nombre = ValidadorDatos.leerTexto("Ingrese nombre del producto: ");
        String marca = ValidadorDatos.leerTexto("Ingrese marca del producto: ");
        int precio = ValidadorDatos.leerEntero("Ingrese precio del producto: ");
        Categoria categoria = seleccionarOCrearCategoria(categorias);
        return new Articulo(nombre, categoria, marca, precio);
    }
    public static Articulo buscarPorId(ArrayList<Articulo> productos, int idBuscado) {
        for (Articulo art : productos) {
            if (art.getId() == idBuscado) {
                return art;
            }
        }
        return null;
    }
    public static void buscarPorNombre(ArrayList<Articulo> productos,ArrayList<Categoria> categorias) {
        System.out.print("Ingrese el nombre del artículo a buscar: ");
        String nombreBuscado = ValidadorDatos.leerTexto("Ingrese el nombre del artículo a buscar: ");
        boolean encontrado = false;
        for (Articulo art : productos) {
            if (art.getNombre().toLowerCase().contains(nombreBuscado)) {
                System.out.println(art);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró ningún artículo con ese nombre.");
        }
    }
    //funcion que reutiliza codigo o recarga de metodo
    public static Articulo buscarPorNombreRetorno(ArrayList<Articulo> productos,String nombreBuscado) {
        System.out.println("Buscando articulo...");
        for (Articulo art : productos) {
            if (art.getNombre().toLowerCase().contains(nombreBuscado)) {
                return art;
            }
        }
        System.out.println("No se encontro ningun articulo.");
        return null;
    }

    public static void modificarArticulo(ArrayList<Articulo> productos, ArrayList<Categoria> categorias) {
        String nombBuscado = ValidadorDatos.leerTexto("Ingrese el nombre del articulo que desea modificar: ");
        Articulo articulo = buscarPorNombreRetorno(productos,nombBuscado);
        if (articulo == null) {
            System.out.println("No se encontro ningun articulo con ese nombre.");
            return;
        }
        int opcion;
        do {
            System.out.println("\nArtículo actual:");
            System.out.println(articulo);
            System.out.println("\nSeleccione que desea modificar:");
            System.out.println("1. Nombre");
            System.out.println("2. Marca");
            System.out.println("3. Precio");
            System.out.println("4. Categoría");
            System.out.println("5. Salir de modificacion");
            System.out.print("Opción: ");
            //aplicar validacion,pero no se repite el menu ya que no tiene un ciclo do while
            opcion = ValidadorDatos.leerEntero("");
            switch (opcion) {
                case 1:
                    String nuevoNombre = ValidadorDatos.leerTexto("Ingrese nuevo nombre: ");
                    articulo.setNombre(nuevoNombre);
                    break;
                case 2:
                    String nuevaMarca = ValidadorDatos.leerTexto("Ingrese nueva marca: ");
                    articulo.setMarca(nuevaMarca);
                    break;
                case 3:
                    try {
                        int nuevoPrecio = ValidadorDatos.leerEntero("Ingrese nuevo precio: ");
                        
                        articulo.setPrecio(nuevoPrecio);
                        System.out.println("precio cambiado con exito");
                    } catch (NumberFormatException e) {
                        System.out.println("Precio incorrecto. No se se pudo cambiar.");
                    }
                    break;
                case 4:
                    Categoria nuevaCategoria = seleccionarOCrearCategoria(categorias);
                    articulo.setCategoria(nuevaCategoria);
                    break;
                case 5:
                    System.out.println("Modificacion finalizada.");
                    break;
                default:
                    System.out.println("Opcion incorrecta.");
            }
        } while (opcion != 5);
    }
    //podria crear una funcion que busque por id asi lo reutilizo

    public static void eliminarArticulo(ArrayList<Articulo> productos) {
        int idBuscado = ValidadorDatos.leerEntero("Ingrese el ID del articulo que desea eliminar: ");
        Articulo articuloAEliminar = buscarPorId(productos, idBuscado);  //realiza la busqueda por id
        for (Articulo art : productos) {
            if (art.getId() == idBuscado) {
                articuloAEliminar = art;
                break;
            }
        }
        if (articuloAEliminar == null) {
            System.out.println("No se encontro ningun articulo con ese ID.");
            return;
        }

        System.out.println("Articulo encontrado:");
        System.out.println(articuloAEliminar);
        System.out.print("¿desea eliminarlo? (s/n): ");
        String confirmacion = scanner.nextLine();

        if (confirmacion.equalsIgnoreCase("s")) {
            productos.remove(articuloAEliminar);
            System.out.println("Articulo eliminado con éxito.");
        } else{
            System.out.println("Eliminacion cancelada.");
        }
    }

    public static Categoria seleccionarOCrearCategoria(ArrayList<Categoria> categorias) {
        String nombreCat = ValidadorDatos.leerTexto("Ingrese nombre de la categoria: ");
        for (Categoria cat : categorias) {
            if (cat.getNombCategoria().equalsIgnoreCase(nombreCat)) {
                return cat;
            }
        }
        Categoria nueva = new Categoria(nombreCat);
        categorias.add(nueva);
        return nueva;
    }
}