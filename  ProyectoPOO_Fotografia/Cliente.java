// Clase que representa a un cliente que puede hacer pedidos
public class Cliente {
    String cedula;
    String nombre;
    String direccion;
    String telefono;

    // Constructor
    public Cliente(String cedula, String nombre, String direccion, String telefono) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    // Método para simular que el cliente realiza un pedido
    public void realizarPedido() {
        System.out.println(nombre + " está realizando un pedido...");
    }

    // Método para mostrar los datos del cliente
    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre + " | Cédula: " + cedula);
        System.out.println("Dirección: " + direccion + " | Teléfono: " + telefono);
    }
}
