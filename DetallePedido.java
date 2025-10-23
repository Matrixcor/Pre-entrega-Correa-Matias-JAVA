package CRUD;

public class DetallePedido {
    private int id;
    private Pedido pedido;
    private Articulo articulo;
    private int cantidad;

    private static int cont = 1;

    public DetallePedido(int id,Pedido pedido, Articulo articulo, int cantidad) {
        this.id = cont++;
        this.pedido = pedido;
        this.articulo = articulo;
        this.cantidad = cantidad;
    }

    // Getters y Setters
    public int getId() { 
        return id;
    }
    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Articulo getArticulo() {
        return articulo;
    }

    public void setArticulo(Articulo articulo) {
        this.articulo = articulo;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "DetallePedido{articulo=" + articulo.getNombre() + ", cantidad=" + cantidad + "}";
    }
}
