public class Main {
    public static void main(String[] args) {

        //Crear un producto
        Producto p1 = new Producto("Laptop", 899.99);

        //Guardar el producto en producto.dat
        GestorProductos.guardarProducto(p1);

        //Leer el producto desde el archivo
        Producto productoLeido = GestorProductos.leerProducto();

        //Mostrar los datos en pantalla
        if (productoLeido != null) {
            System.out.println("Datos del producto leído");
            System.out.println("Nombre: " + productoLeido.getNombre());
            System.out.println("Precio: " + productoLeido.getPrecio());
            //o directamente podriamos usar System.out.println(productoLeido);
        }
    }
}
