
// Importa la clase Scanner para leer datos del usuario desde el teclado
import java.util.Scanner;

// Clase principal donde se ejecuta el programa
public class Main {
    public static void main(String[] args) {
        // Se crea un objeto Scanner para leer los datos ingresados por el usuario
        Scanner sc = new Scanner(System.in);

        // ====================== DATOS DEL CLIENTE ======================
        System.out.println("=== DATOS DEL CLIENTE ===");
        System.out.print("Cédula: ");
        String cedula = sc.nextLine();
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Dirección: ");
        String direccion = sc.nextLine();
        System.out.print("Teléfono: ");
        String telefono = sc.nextLine();

        // Se crea un objeto cliente con los datos ingresados
        Cliente cliente = new Cliente(cedula, nombre, direccion, telefono);

        // ====================== SELECCIÓN DEL PRODUCTO ======================
        System.out.println("\n=== PRODUCTOS DISPONIBLES ===");
        System.out.println("1. Cámara");
        System.out.println("2. Impresión");
        System.out.print("Seleccione un producto (1-2): ");
        int opcionProducto = sc.nextInt();

        // Variable para guardar el producto elegido
        Producto productoSeleccionado = null;

        // ====================== SI ELIGE CÁMARA ======================
        if (opcionProducto == 1) {
            System.out.println("\n=== MARCAS DE CÁMARAS ===");
            System.out.println("1. Canon");
            System.out.println("2. Nikon");
            System.out.println("3. Sony");
            System.out.print("Seleccione una marca (1-3): ");
            int marca = sc.nextInt();

            Camara camara = null; // Variable para guardar la cámara seleccionada

            // ---------- Modelos según la marca ----------
            if (marca == 1) {
                System.out.println("\nModelos Canon:");
                System.out.println("1. EOS R10 - $1200");
                System.out.println("2. EOS 90D - $1500");
                System.out.println("3. PowerShot G7X - $900");
                System.out.print("Elija un modelo: ");
                int modelo = sc.nextInt();

                // Dependiendo del modelo, se asigna una cámara con precio distinto
                if (modelo == 1)
                    camara = new Camara(1, "Cámara Canon", 1200, "Canon", "EOS R10");
                else if (modelo == 2)
                    camara = new Camara(2, "Cámara Canon", 1500, "Canon", "EOS 90D");
                else
                    camara = new Camara(3, "Cámara Canon", 900, "Canon", "PowerShot G7X");

            } else if (marca == 2) {
                System.out.println("\nModelos Nikon:");
                System.out.println("1. D5600 - $950");
                System.out.println("2. Z50 - $1300");
                System.out.println("3. Coolpix P1000 - $1100");
                System.out.print("Elija un modelo: ");
                int modelo = sc.nextInt();

                if (modelo == 1)
                    camara = new Camara(4, "Cámara Nikon", 950, "Nikon", "D5600");
                else if (modelo == 2)
                    camara = new Camara(5, "Cámara Nikon", 1300, "Nikon", "Z50");
                else
                    camara = new Camara(6, "Cámara Nikon", 1100, "Nikon", "Coolpix P1000");

            } else {
                System.out.println("\nModelos Sony:");
                System.out.println("1. Alpha A7III - $1800");
                System.out.println("2. ZV-E10 - $1200");
                System.out.println("3. Cyber-shot RX100 - $950");
                System.out.print("Elija un modelo: ");
                int modelo = sc.nextInt();

                if (modelo == 1)
                    camara = new Camara(7, "Cámara Sony", 1800, "Sony", "Alpha A7III");
                else if (modelo == 2)
                    camara = new Camara(8, "Cámara Sony", 1200, "Sony", "ZV-E10");
                else
                    camara = new Camara(9, "Cámara Sony", 950, "Sony", "Cyber-shot RX100");
            }

            // Se guarda la cámara seleccionada
            productoSeleccionado = camara;

            // ====================== SI ELIGE IMPRESIÓN ======================

        } else if (opcionProducto == 2) {
            System.out.println("\n=== OPCIONES DE IMPRESIÓN ===");
            System.out.println("1. A color ($100)");
            System.out.println("2. Blanco y negro ($70)");
            System.out.print("Seleccione una opción (1-2): ");
            int opcion = sc.nextInt();

            String tipo;
            double precio;

            if (opcion == 1) {
                tipo = "A color";
                precio = 100.0;
            } else {
                tipo = "Blanco y negro";
                precio = 70.0;
            }

            // 🔹 Se crea una foto y se asocia a la impresión
            // 🔹 Se crea una foto y se asocia a la impresión
            Foto foto = new Foto("foto1.jpg", 2.5, "1080p");
            Foto[] fotos = { foto };

            // 🔹 Se crea la impresión (objeto de la clase hija Impresion)
            // la variable es de tipo Producto (clase padre)
            Producto impresion = new Impresion(10, "Impresión " + tipo, precio, tipo, fotos);

            // 🔹 Muestra los datos completos de la impresión
            ((Impresion) impresion).mostrarImpresion();
            ((Impresion) impresion).imprimirFoto();

            // 🔹 Se asigna el producto seleccionado
            productoSeleccionado = impresion;

        }

        // ====================== CREAR Y MOSTRAR PEDIDO ======================
        // Se crea un arreglo con el producto seleccionado
        Producto[] productos = { productoSeleccionado };

        // Se crea el pedido del cliente
        Pedido pedido = new Pedido(cliente, productos);

        // Se muestra toda la información del pedido
        pedido.mostrarPedido();

        // Se cierra el escáner
        sc.close();
    }
}
