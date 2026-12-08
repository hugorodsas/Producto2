import java.time.LocalDate;

public class TestProducto {

    public static void main(String[] args) {
    //Hacemos el main
        Electronico electronico =
                new Electronico("Ordenador", 800, 2, 24);

        Alimento alimento =
                new Alimento("Leche", 1.20, 6,
                        LocalDate.of(2026, 12, 31));

        System.out.println("PRODUCTO ELECTRÓNICO");
        electronico.mostrarInformacion();

        System.out.println("\nPRODUCTO ALIMENTICIO");
        alimento.mostrarInformacion();

        try {
            Producto incorrecto =
                    new Producto("Producto erróneo", -10, 1);

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
