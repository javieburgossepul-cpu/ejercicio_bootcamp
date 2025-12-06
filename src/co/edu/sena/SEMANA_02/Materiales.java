package co.edu.sena.SEMANA_02;

public class Materiales {
    private String nombre;
    private String cantidad;
    private double precio;
    private String categoria;
    private Proveedor proveedor;  // ← AQUÍ usa Proveedor

    // Constructor vacío
    public Materiales() {
    }

    // Constructor completo
    public Materiales(String nombre, String cantidad, double precio, String categoria, Proveedor proveedor) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio;
        this.categoria = categoria;
        this.proveedor = proveedor;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    // MÉTODO DE NEGOCIO: Calcular valor total
    public double calcularValorTotal() {
        try {
            double cant = Double.parseDouble(cantidad);
            return cant * precio;
        } catch (Exception e) {
            return 0;
        }
    }

    @Override
    public String toString() {
        return nombre + " - Cantidad: " + cantidad + " - Precio: $" + precio;
    }
}