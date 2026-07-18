package llanquihue.tour.data;

import llanquihue.tour.util.RutInvalidoException;
import llanquihue.tour.model.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LectorArchivos {

    public static void leerArchivos(String ruta, GestorDatos gestor) {

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(";");

                switch (datos[0].toUpperCase()) {

                        case "CLIENTE":

                            gestor.agregarCliente(new Cliente(
                                    datos[1],
                                    new Rut(datos[2]),
                                    new Direccion(datos[3], datos[4]),
                                    datos[5],
                                    datos[6]
                            ));

                            break;

                        case "GUIA":

                            gestor.agregarGuia(new GuiaTuristico(
                                    datos[1],
                                    new Rut(datos[2]),
                                    new Direccion(datos[3], datos[4]),
                                    datos[5]
                            ));


                            break;

                        case "OPERADOR":

                            gestor.agregarOperador(new OperadorTransporte(
                                    datos[1],
                                    new Rut(datos[2]),
                                    new Direccion(datos[3], datos[4]),
                                    datos[5]
                            ));

                            break;

                        case "PROVEEDOR":

                            gestor.agregarProveedor(new ProveedorAlojamiento(
                                    datos[1],
                                    new Rut(datos[2]),
                                    new Direccion(datos[3], datos[4]),
                                    datos[5]
                            ));

                            break;

                        case "PRODUCTO":

                            gestor.agregarProducto(new Producto(
                                    datos[1],
                                    datos[2],
                                    Double.parseDouble(datos[3])
                            ));

                            break;

                        case "ORDEN":

                            Cliente cliente = gestor.buscarCliente(datos[1]);
                            Producto producto = gestor.buscarProducto(datos[2]);
                            Tarjeta tarjeta = new Tarjeta(
                                    datos[3],
                                    datos[4],
                                    datos[5]
                            );

                            OrdenDeCompra orden = new OrdenDeCompra(
                                    cliente,
                                    producto,
                                    tarjeta
                            );

                            gestor.agregarOrden(orden);

                            break;
                    }
                }

            } catch (IOException | RutInvalidoException e) {

                System.out.println("Error al leer el archivo: " + e.getMessage());

            }

        }

    }

