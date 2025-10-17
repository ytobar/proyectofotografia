// 🌟 Clase que representa una fotografía tomada con una cámara
public class Foto {

    // 🧩 Atributos (características de la foto)
    String fichero;     // Nombre del archivo de la foto (por ejemplo: "foto1.jpg")
    double tamaño;      // Tamaño del archivo en MB (megabytes)
    String resolucion;  // Resolución de la imagen (por ejemplo: "1080p" o "4K")

    // 🚀 Constructor: se ejecuta al crear una nueva foto
    public Foto(String fichero, double tamaño, String resolucion) {
        this.fichero = fichero;
        this.tamaño = tamaño;
        this.resolucion = resolucion;
    }

    // 🖨️ Método para "imprimir" una foto (simula que se imprime)
    public void print() {
        System.out.println("🖨️ Imprimiendo foto: " + fichero);
    }

    // 📸 Método para mostrar toda la información de la foto
    public void mostrarFoto() {
        System.out.println("📸 Foto: " + fichero +
                           " | Tamaño: " + tamaño + "MB" +
                           " | Resolución: " + resolucion);
    }
}
