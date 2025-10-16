// 📷 Clase Camara: representa una cámara fotográfica que puede tomar fotos
// Hereda de la clase Producto
public class Camara extends Producto {

    // 📸 Atributos propios de la cámara
    String marca;   // Marca de la cámara (Canon, Nikon, Sony, etc.)
    String modelo;  // Modelo de la cámara

    // 🏗️ Constructor: sirve para crear una cámara con sus datos
    public Camara(int numero, String nombre, double precio, String marca, String modelo) {
        super(numero, nombre, precio); // Usa el constructor de Producto
        this.marca = marca;
        this.modelo = modelo;
    }

    // 📸 Método que simula tomar una foto
    public void tomarFoto() {
        System.out.println("📷 Tomando foto con cámara " + marca + " modelo " + modelo);
    }

    // 🧾 Método para mostrar la información de la cámara
    public void mostrarCamara() {
        System.out.println("📷 Cámara: " + marca + " - " + modelo + " | Precio: $" + precio);
    }
}
