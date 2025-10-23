package CRUD;
import java.util.ArrayList;
import java.util.List;

public class Pedido {
    
    private int id;
    private Usuario usuario;
    
    private List<DetallePedido> detalles;
    private static int cont = 1;
    public Pedido(int id, Usuario usuario) {
        this.id = cont++;
        this.usuario = usuario;
        this.detalles = new ArrayList<>();
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<DetallePedido> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<DetallePedido> detalles) {
        this.detalles = detalles;
    }

    @Override
    public String toString() {
        return "Pedido{id=" + id + ", usuario=" + usuario.getNombre() + ", detalles=" + detalles.size() + "}";
    }
}
