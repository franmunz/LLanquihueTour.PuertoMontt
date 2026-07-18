package llanquihue.tour.model;

public class OrdenDeCompra {

    private Cliente cliente;
    private Producto producto;
    private Tarjeta tarjeta;

    public OrdenDeCompra(Cliente cliente, Producto producto, Tarjeta tarjeta){
        this.cliente = cliente;
        this.producto = producto;
        this.tarjeta = tarjeta;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public Tarjeta getTarjeta() {
        return tarjeta;
    }


    @Override
    public String toString() {

        return "\n===== ORDEN DE COMPRA =====\n"
                + "\n---- Cliente ----\n"
                + cliente
                + "\n\n---- Producto adquirido ----\n"
                + producto
                + "\n\n---- Forma de pago ----\n"
                + tarjeta;
    }
}
