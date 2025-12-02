import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class GestorProductos {

    private static final String ARCHIVO = "producto.dat";

    //Guarda un objeto Producto en el archivo
    public static void guardarProducto(Producto producto) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {

            oos.writeObject(producto);
            System.out.println("Producto guardado en " + ARCHIVO);

        } catch (IOException e) {
            System.out.println("Error al guardar el producto: " + e.getMessage());
        }
    }

    //Lee un objeto Producto desde el archivo
    public static Producto leerProducto() {
        Producto producto = null;

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(ARCHIVO))) {

            producto = (Producto) ois.readObject();
            System.out.println("Producto leído desde " + ARCHIVO);

        } catch (FileNotFoundException e) {
            System.out.println("No se encontró el archivo " + ARCHIVO);
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer el producto: " + e.getMessage());
        }

        return producto;
    }
}
