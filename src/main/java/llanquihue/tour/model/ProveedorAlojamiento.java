package llanquihue.tour.model;

public class ProveedorAlojamiento extends Persona {

    private String lugarAlojamiento;

    public ProveedorAlojamiento(String nombre, Rut rut, Direccion direccion, String lugarAlojamiento){
        super(nombre, rut, direccion);
        this.lugarAlojamiento = lugarAlojamiento;
    }


    @Override
    public String toString() {
        return "Alojamiento: " + getNombre() + "\nLugar: " + lugarAlojamiento;
    }

    @Override
    public void registrar() {
        System.out.println("Proveedor de alojamiento registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }

}
