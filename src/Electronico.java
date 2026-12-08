//Clase que extiende de Producto
public class Electronico extends Producto {
    //Creamos la variable y el constructor
    private int garantia;

    public Electronico(String nombre, double precio, int cantidad, int garantia) {

        super(nombre, precio, cantidad);
        if (garantia < 0) {
            throw new IllegalArgumentException(
                    "La garantía no puede ser negativa."
            );
        }
        this.garantia = garantia;
    }
    //Sobreescribimos el metodo
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Garantía: " + garantia + " meses");
    }
}
