// Clase Impresion: representa un servicio de impresión de fotos
// Hereda de la clase abstracta Producto
public class Impresion extends Producto {

    // 🎨 Atributos propios de la impresión
    String color;   // Puede ser "A color" o "Blanco y negro"
    Foto[] fotos;   // Arreglo con las fotos que se van a imprimir

    // 🏗️ Constructor: sirve para crear una impresión con sus datos
    public Impresion(int numero, String nombre, double precio, String color, Foto[] fotos) {
        // Llama al constructor de la clase padre (Producto)
        super(numero, nombre, precio);
        this.color = color;   // Asigna el tipo de impresión
        this.fotos = fotos;   // Asigna las fotos a imprimir
    }

    // 🖨️ Método para simular la impresión de las fotos
    public void imprimirFoto() {
        System.out.println("🖨️ Imprimiendo fotos en " + color);
    }

    // 📄 Método para mostrar toda la información de la impresión
    public void mostrarImpresion() {
        System.out.println("\n--- IMPRESIÓN ---");
        System.out.println("Tipo: " + color);     // Muestra si es a color o blanco y negro
        System.out.println("Nombre: " + nombre);  // Muestra el nombre del servicio
        System.out.println("Precio: $" + precio); // Muestra el precio
        System.out.println("Fotos incluidas:");   // Muestra las fotos que se van a imprimir
        
        // 🔁 Recorre cada foto y muestra sus datos
        for (Foto f : fotos) {
            f.mostrarFoto(); // Llama al método mostrarFoto() de la clase Foto
        }
    }
}
