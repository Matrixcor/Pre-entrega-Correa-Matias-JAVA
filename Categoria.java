package CRUD;

public class Categoria {
    private static int cont = 1;
    private int id;
    private String nombCategoria;
   
    public Categoria(){}

    public Categoria(String nombCategoria){
        this.id = cont++;
        this.nombCategoria = nombCategoria;
    }
    //getters y setters
    public int getCatId(){
        return id;
    }
    public String getNombCategoria(){
        return nombCategoria;
    }
    public void setNombCategoria(String nuevaCategoria){
        this.nombCategoria = nuevaCategoria;
    }

    @Override
    public String toString(){
        return "{ Categoria id= "+id+" categoria= "+nombCategoria+" }";
    }
}