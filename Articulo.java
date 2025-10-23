package CRUD;

public class Articulo {
    
    private int id;
    private String nombre;
    private Categoria categoria;
    private String marca;
    private int precio;

    private static int cont = 1;

    public Articulo(){};

    public Articulo(String nombre, Categoria categoria, String marca, int precio){
        this.id = cont ++;
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.precio = precio;
    }
    //getters and setters de la clase articulos
    public int getId(){
        return id;
    }
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public Categoria getCategoria(){
        return categoria;
    }
    public void setCategoria(Categoria categoria){
        this.categoria = categoria;
    }
    public String getMarca(){
        return marca;
    }
    public void setMarca(String marca){
        this.marca = marca;
    }
    public int getPrecio(){
        return precio;
    }
    public void setPrecio(int precio){
        this.precio = precio;
    }
    @Override
    public String toString(){
        return "Articulo { id= "+id+" nombre= "+nombre+" categoria= "+categoria+" marca= "+marca+" precio= "+precio+" }";
    }
}