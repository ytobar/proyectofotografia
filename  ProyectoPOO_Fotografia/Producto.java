// Clase abstracta base para todos los productos
public abstract class Producto {
    int numero;
    String nombre;
    double precio;

    public Producto(int numero, String nombre, double precio) {
        this.numero = numero;
        this.nombre = nombre;
        this.precio = precio;
    }

    public double getPrecio() {
        return precio;
    }

    public void mostrarProducto() {
        System.out.println("Producto: " + nombre + " | Precio: $" + precio);
    }
}
