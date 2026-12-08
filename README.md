Crea la clase Producto con los atributos nombre, precio y cantidad, y un constructor
que los inicialice. El precio y la cantidad no pueden ser negativos
(IllegalArgumentException). Añade el método calcularValorTotal(), que devuelve
precio por cantidad.

    • Electronico extiende Producto y añade garantia (meses, tipo int, no
    negativa).
    
    • Alimento extiende Producto y añade fechaCaducidad (tipo LocalDate, no nula).
    
    • Cada clase tiene su mostrarInformacion().
    
Pista de API: LocalDate.of(2026, 12, 31) crea una fecha.

Clase de prueba: TestProducto. Crea un electrónico y un alimento, y comprueba
que un precio negativo se rechaza.
