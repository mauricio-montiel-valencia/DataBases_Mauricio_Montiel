package data;

import config.ConexionBD;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ProductoDAO {

    public void insertar(Producto producto) {
        String sql = "INSERT INTO producto (codigo, nombre, precio, stock) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, producto.getCodigo());
            ps.setString(2, producto.getNombre());
            ps.setDouble(3, producto.getPrecio());
            ps.setInt(4, producto.getStock());

            ps.executeUpdate();
            System.out.println("Producto registrado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al registrar producto: " + e.getMessage());
        }
    }

    public void listar() {
        String sql = "SELECT id_producto, codigo, nombre, precio, stock FROM producto ORDER BY id_producto";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_producto") + " | " +
                    rs.getString("codigo") + " | " +
                    rs.getString("nombre") + " | " +
                    rs.getDouble("precio") + " | stock: " +
                    rs.getInt("stock")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
    }

    public double obtenerPrecioPorId(int idProducto) {
        String sql = "SELECT precio FROM producto WHERE id_producto = ?";
        double precio = 0;

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    precio = rs.getDouble("precio");
                }
            }

        } catch (Exception e) {
            System.out.println("Error al consultar precio: " + e.getMessage());
        }

        return precio;
    }
}