package dao;

import conexion.conexionBD;
import modelo.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductoDAO {
    conexionBD conexionBD = new conexionBD();

// insertar productos
    public void insertarProducto(Producto producto) {
        String sql = "INSERT INTO productos(nombre, precio, stock) VALUES (?,?,?)";

        try {

            Connection conexion = conexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, producto.getNombre()   );
            ps.setDouble(2,producto.getPrecio());
            ps.setInt(3,producto.getStock());

            ps.executeUpdate();

            System.out.println("Producto insertado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // consultar productos

    public void consultarProductos() {

        String sql = "SELECT * FROM productos";

        try {

            Connection conexion = conexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id_producto") + " - " +
                                rs.getString("nombre") + " - " +
                                rs.getDouble("precio") + " - " +
                                rs.getInt("stock")
                );
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ACTUALIZAR
    public void actualizarProducto(Producto producto) {

        String sql = "UPDATE productos SET nombre=?, precio=?, stock=? WHERE id_producto=?";

        try {

            Connection conexion = conexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setString(1, producto.getNombre());
            ps.setDouble(2, producto.getPrecio());
            ps.setInt(3, producto.getStock());
            ps.setInt(4, producto.getId());

            ps.executeUpdate();

            System.out.println("Producto actualizado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
 // ELIMINAR
    public void eliminarProducto(int id_producto) {

        String sql = "DELETE FROM productos WHERE id_producto=?";

        try {

            Connection conexion = conexionBD.conectar();
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id_producto);
            ps.executeUpdate(); System.out.println("Producto eliminado");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}










