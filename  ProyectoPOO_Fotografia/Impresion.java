

// Clase Impresion: representa un servicio de impresión de fotos
// Hereda de la clase abstracta Producto
public class Impresion extends Producto {

    String color;   // Puede ser "A color" o "Blanco y negro"
    Foto[] fotos;   // Arreglo con las fotos que se van a imprimir

    public Impresion(int numero, String nombre, double precio, String color, Foto[] fotos) {
        super(numero, nombre, precio);
        this.color = color;
        this.fotos = fotos;
    }

    // 🖨️ Simula el proceso de impresión
    public void imprimirFoto() {
        System.out.println("\n🖨️ Iniciando impresión en " + color + "...");
        for (Foto f : fotos) {
            f.print(); // Imprime cada foto
        }
    }

    // 📄 Muestra toda la información de la impresión
    public void mostrarImpresion() {
        System.out.println("\n--- IMPRESIÓN ---");
        System.out.println("Tipo: " + color);
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Fotos incluidas:");
        for (Foto f : fotos) {
            f.mostrarFoto(); // Muestra cada foto con su tamaño y resolución
        }
    }
}
