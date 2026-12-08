public class Producto {
    //Creamos  las variables y el constructor
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {

        if (precio < 0 || cantidad < 0) {
            throw new IllegalArgumentException(
                    "El precio y la cantidad no pueden ser negativos."
            );
        }

        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    //Hacemos los metodos para calcular y mostrarInformacion
    public double calcularValorTotal() {
        return precio * cantidad;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Valor total: " + calcularValorTotal());
    }
}
