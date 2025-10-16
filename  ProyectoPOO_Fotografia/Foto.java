// 🌟 Clase que representa una fotografía tomada con una cámara
public class Foto {

    // 🧩 Atributos (características de la foto)
    String fichero;     // Nombre del archivo de la foto (por ejemplo: "foto1.jpg")
    double tamaño;      // Tamaño del archivo en MB (megabytes)
    String resolucion;  // Resolución de la imagen (por ejemplo: "1080p" o "4K")

    // 🚀 Constructor: se ejecuta al crear una nueva foto
    // Sirve para darle valores iniciales a los atributos de la clase
    public Foto(String fichero, double tamaño, String resolucion) {
        this.fichero = fichero;        // Guarda el nombre del archivo
        this.tamaño = tamaño;          // Guarda el tamaño del archivo
        this.resolucion = resolucion;  // Guarda la resolución de la imagen
    }

    // 🖨️ Método para "imprimir" una foto (muestra un mensaje en pantalla)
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
