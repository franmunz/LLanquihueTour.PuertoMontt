package llanquihue.tour.model;

public class Cliente extends Persona {

    private String correo;
    private String telefono;

    public Cliente(String nombre, Rut rut, Direccion direccion, String correo, String telefono) {
        super(nombre, rut, direccion);
        this.correo = correo;
        this.telefono = telefono;
    }


    @Override
    public String toString() {
        return super.toString() + "\nCorreo: " + correo + "\nTeléfono: " + telefono;
    }

    @Override
    public void registrar() {
        System.out.println("Cliente registrado correctamente.");
    }

    @Override
    public void mostrarDatos(){
        System.out.println("Cliente");
        System.out.println(this);
    }
}
