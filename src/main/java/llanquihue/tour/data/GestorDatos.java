package llanquihue.tour.data;

import llanquihue.tour.interfaces.Registrable;
import llanquihue.tour.model.*;
import java.util.ArrayList;
import java.util.HashMap;

public class GestorDatos {

    private ArrayList<Cliente> clientes;
    private ArrayList<GuiaTuristico> guias;
    private ArrayList<OperadorTransporte> operadores;
    private ArrayList<ProveedorAlojamiento> proveedores;
    private ArrayList<Producto> productos;
    private ArrayList<OrdenDeCompra> ordenes;
    private ArrayList<Registrable> registros;
    private HashMap<String, Cliente> mapaClientes;

    public GestorDatos() {

        clientes = new ArrayList<>();
        guias = new ArrayList<>();
        operadores = new ArrayList<>();
        proveedores = new ArrayList<>();
        productos = new ArrayList<>();
        ordenes = new ArrayList<>();
        registros = new ArrayList<>();
        mapaClientes = new HashMap<>();

    }

    public void agregarCliente(Cliente cliente) {

        clientes.add(cliente);
        registros.add(cliente);

        mapaClientes.put(cliente.getRut().getNumero(), cliente);
    }

    public void agregarGuia(GuiaTuristico guia) {

        guias.add(guia);
        registros.add(guia);

    }

    public void agregarOperador(OperadorTransporte operador) {

        operadores.add(operador);
        registros.add(operador);

    }

    public void agregarProveedor(ProveedorAlojamiento proveedor) {

        proveedores.add(proveedor);
        registros.add(proveedor);

    }

    public void agregarProducto(Producto producto) {

        productos.add(producto);

    }

    public void agregarOrden(OrdenDeCompra orden) {

        ordenes.add(orden);

    }

    public Cliente buscarCliente(String rut) {

        return mapaClientes.get(rut);

    }

    public Producto buscarProducto(String nombre) {

        for (Producto producto : productos) {

            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }

        }

        return null;
    }


    public void mostrarRegistros() {

        System.out.println("\n===== REGISTROS DEL SISTEMA =====\n");

        for (Registrable registro : registros) {

            registro.mostrarDatos();

            if (registro instanceof Cliente) {
                System.out.println("Categoría: Cliente");

            } else if (registro instanceof GuiaTuristico) {
                System.out.println("Categoría: Guía Turístico");

            } else if (registro instanceof OperadorTransporte) {
                System.out.println("Categoría: Operador de Transporte");

            } else if (registro instanceof ProveedorAlojamiento) {
                System.out.println("Categoría: Proveedor de Alojamiento");

            }

            System.out.println("--------------------------------------");
        }

    }

    public void mostrarProductos() {

        System.out.println("===== PRODUCTOS =====");

        for (Producto producto : productos) {
            System.out.println(producto);
        }

    }

    public void mostrarOrdenes() {

        for (OrdenDeCompra orden : ordenes) {
            System.out.println(orden);
        }
    }


    public void filtrarProductosPrecio(double precioMaximo) {
        System.out.println("Productos hasta $" + precioMaximo);

        for (Producto producto : productos) {

            if (producto.getPrecio() <= precioMaximo) {
                System.out.println(producto);
            }
        }
    }


}

