import java.time.LocalDate;
//Clase que extiende de Producto
public class Alimento extends Producto {
    //Creamos la variable y el constructor
    private LocalDate fechaCaducidad;

    public Alimento(String nombre, double precio, int cantidad,
                    LocalDate fechaCaducidad) {

        super(nombre, precio, cantidad);
        if (fechaCaducidad == null) {
            throw new IllegalArgumentException(
                    "La fecha de caducidad no puede ser nula."
            );
        }
        this.fechaCaducidad = fechaCaducidad;
    }
    //Sobreescribimos el metodo
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Fecha de caducidad: " + fechaCaducidad);
    }
}
