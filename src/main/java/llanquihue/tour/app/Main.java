package llanquihue.tour.app;

import llanquihue.tour.data.GestorDatos;
import llanquihue.tour.data.LectorArchivos;
import llanquihue.tour.model.*;

public class Main {

    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        LectorArchivos.leerArchivos("datos.txt", gestor);

        gestor.mostrarRegistros();
        System.out.println();

        gestor.mostrarOrdenes();

        System.out.println("\n===== BUSQUEDA DE CLIENTE =====");

        Cliente cliente = gestor.buscarCliente("20654347-k");

        if(cliente != null){

            System.out.println(cliente);

        }else{

            System.out.println("Cliente no encontrado.");

        }

        System.out.println("\n===== FILTRO DE PRODUCTOS =====");

        gestor.filtrarProductosPrecio(20000);

    }
}


