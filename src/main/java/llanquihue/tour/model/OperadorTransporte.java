package llanquihue.tour.model;

public class OperadorTransporte extends Persona {

    private String operadorTransporte;

    public OperadorTransporte(String nombre, Rut rut, Direccion direccion, String operadorTransporte) {
        super(nombre, rut, direccion);
        this.operadorTransporte = operadorTransporte;
    }

    @Override
    public String toString() {
        return "Nombre operador: " + getNombre() + "\nTipo de transporte: " + operadorTransporte;
    }

    @Override
    public void registrar() {
        System.out.println("Operador de transporte registrado correctamente.");
    }

    @Override
    public void mostrarDatos() {
        System.out.println(this);
    }
}
