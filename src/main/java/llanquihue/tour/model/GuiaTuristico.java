package llanquihue.tour.model;

public class GuiaTuristico extends Persona{

    private String especialidad;

    public GuiaTuristico(String nombre, Rut rut, Direccion direccion, String especialidad){
        super(nombre, rut, direccion);
        this.especialidad = especialidad;
    }

    @Override
    public String toString() {
        return "Nombre Guia: " + getNombre() + "\nEspecialidad: " + especialidad;
    }

    @Override
    public void registrar() {
        System.out.println("Guía turístico registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println("Guia turistico");
        System.out.println(this);
    }
}
