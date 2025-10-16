import java.util.Date;

// Clase que representa un pedido hecho por un cliente
public class Pedido {
    Cliente cliente;
    Producto[] productos;
    Date fecha;
    double total;

    public Pedido(Cliente cliente, Producto[] productos) {
        this.cliente = cliente;
        this.productos = productos;
        this.fecha = new Date();
        this.total = calcularTotal();
    }

    public double calcularTotal() {
        double suma = 0;
        for (Producto p : productos) {
            suma += p.getPrecio();
        }
        return suma;
    }

    public void mostrarPedido() {
        System.out.println("\n--- 🧾 DETALLES DEL PEDIDO ---");
        cliente.mostrarDatos();
        System.out.println("Fecha del pedido: " + fecha);
        cliente.realizarPedido();

        System.out.println("\n--- PRODUCTOS COMPRADOS ---");
        for (Producto p : productos) {
            p.mostrarProducto();
        }

        System.out.println("\nTotal a pagar: $" + total);
    }
}
