package llanquihue.tour.model;

import llanquihue.tour.interfaces.Registrable;

public abstract class Persona implements Registrable {

    private String nombre;
    private Rut rut;
    private Direccion direccion;

    public Persona(String nombre,Rut rut, Direccion direccion){
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public Rut getRut() {
        return rut;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nRUT: " + rut + "\nDireccion: " + direccion;
    }
}
