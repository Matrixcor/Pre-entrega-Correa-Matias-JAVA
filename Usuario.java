package CRUD;

public class Usuario {
    private int id;
    private String nombre;
    private String email;

    private static int cont = 1;
    
    public Usuario() {};

    // constructor
    public Usuario(String nombre, String email) {
        this.id = cont++;
        this.nombre = nombre;
        this.email = email;
    }

    // Getters y Setters
    public int getId() { 
        return id;
    }
    public String getNombre() { 
        return nombre; 
    }
    public void setNombre(String nombre) { 
        this.nombre = nombre; 
    }
    public String getEmail() { 
        return email; 
    }
    public void setEmail(String email) { 
        this.email = email; 
    }
    
    // toString para depuración
    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "', email='" + email + "'}";
    }
}