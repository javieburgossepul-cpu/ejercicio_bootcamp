package co.edu.sena.SEMANA_02;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE MATERIALES ===\n");

        // Crear proveedor usando constructor completo
        Proveedor proveedor1 = new Proveedor("Materiales SA", "3001234567", "Calle 123");
        System.out.println("Proveedor creado: " + proveedor1);

        // Crear material usando constructor completo
        Materiales material1 = new Materiales("Cemento 50kg", "100", 25000, "Construcción", proveedor1);
        System.out.println("\nMaterial creado: " + material1);

        // Usar todos los métodos que daban advertencia
        System.out.println("\n=== USANDO TODOS LOS MÉTODOS ===");

        // 1. Usar constructor vacío
        Materiales material2 = new Materiales();
        material2.setNombre("Ladrillos");
        material2.setCantidad("500");
        material2.setPrecio(1200);
        material2.setCategoria("Construcción");
        material2.setProveedor(proveedor1);
        System.out.println("Material 2 creado con constructor vacío: " + material2);

        // 2. Usar getCategoria() (que decía que no se usaba)
        System.out.println("\nCategorías:");
        System.out.println("Material 1: " + material1.getCategoria());
        System.out.println("Material 2: " + material2.getCategoria());

        // 3. Usar calcularValorTotal()
        System.out.println("\nValores totales:");
        System.out.println("Cemento: $" + material1.calcularValorTotal());
        System.out.println("Ladrillos: $" + material2.calcularValorTotal());

        // 4. Modificar usando setters
        System.out.println("\nModificando materiales:");
        material1.setCantidad("150");  // Cambiar cantidad
        material1.setPrecio(26000);    // Cambiar precio
        System.out.println("Cemento modificado: " + material1);
        System.out.println("Nuevo valor: $" + material1.calcularValorTotal());

        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}