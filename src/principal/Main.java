package principal;

import dao.ProductoDAO;
import modelo.Producto;

public class Main {

    public static void main(String[] args) {

        ProductoDAO dao = new ProductoDAO();

        //insertar
        Producto producto1 = new Producto(0,"Mouse Gamer", 12000,5);
        dao.insertarProducto(producto1);

        //consultar
        dao.consultarProductos();

        //actualizar
        Producto producto2 = new Producto(1, "teclado Mecánico", 25000, 10);
        dao.actualizarProducto(producto2);

        //eliminar
        dao.eliminarProducto(1);
    }
}