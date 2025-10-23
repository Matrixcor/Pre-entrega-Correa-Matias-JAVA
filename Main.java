package CRUD;

import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    
    public static void main(String[] args){

        final ArrayList<Articulo> productos = new ArrayList<>();
        final ArrayList<Categoria> categorias = new ArrayList<>();
        final ArrayList<Usuario> usuarios = new ArrayList<>();
        final Scanner scanner = new Scanner(System.in);

        System.out.println("Este programa Gestion un CRUD de articulos y usuarios");
        int opcionMain;
        do {
            System.out.println("\nDesea operar con USUARIOS o con ARTICULOS");
            System.out.println("\nPresione '1' para Usuario");
            System.out.println("Presione '2' para Articulo");
            System.out.println("Presione '3' para Salir");
            System.out.print("Opción: ");
            opcionMain = scanner.nextInt();
            switch (opcionMain) {
                case 1:
                    manejoUsuarios(usuarios, scanner);
                    break;
                case 2:
                    manejoArticulos(productos, categorias, scanner);
                    break;
                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }

        } while (opcionMain !=3);
    }
//futura carga de articulos para crear pedidos
    public static void manejoUsuarios(ArrayList<Usuario> usuarios,Scanner scanner) {
        int opcionUsr;
        do {
                
            System.out.println("\nPresione '1' para Crear un usuario");
            System.out.println("Presione '2' para Modificar un Usuario");
            System.out.println("Presione '3' para Eliminar un Usuario");
            System.out.println("Presione '4' para Salir");
            System.out.print("Opción: ");
            opcionUsr = scanner.nextInt();
            switch (opcionUsr) {
                case 1:
                    ManagerUsr.crearUsuario(usuarios);
                    break;
                case 2:
                    ManagerUsr.modificarUsuario(usuarios);
                    break;
                case 3:
                    ManagerUsr.eliminarUsuario(usuarios);
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcionUsr != 4);
        scanner.close();
    }
    public static void manejoArticulos(ArrayList<Articulo> productos,ArrayList<Categoria> categorias, Scanner scanner){
        int opcionArt;
        do {
            System.out.println("\nPresione '1' para Cargar un artículo");
            System.out.println("Presione '2' para Buscar artículos");
            System.out.println("Presione '3' para Modificar un artículo");
            System.out.println("Presione '4' para Eliminar un artículo");
            System.out.println("Presione '5' para Salir");
            System.out.print("Opción: ");
            opcionArt = scanner.nextInt();
            switch (opcionArt) {
                case 1:
                    Articulo nuevo = ManagerArt.crearArticulo(categorias);
                    productos.add(nuevo);
                    System.out.println("Articulo creado: " + nuevo);
                    break;
                case 2:
                    ManagerArt.buscarPorNombre(productos,categorias);
                    break;
                case 3:
                    ManagerArt.modificarArticulo(productos, categorias);
                    break;
                case 4:
                    ManagerArt.eliminarArticulo(productos);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (opcionArt != 5);
        scanner.close();
    }   
}
    

