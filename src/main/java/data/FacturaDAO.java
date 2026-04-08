package data;

import config.ConexionBD;
import model.DetalleFactura;
import model.Factura;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

public class FacturaDAO {

    public void crearFactura(Factura factura) {
        String sqlFactura = "INSERT INTO factura (id_cliente, total) VALUES (?, ?)";
        String sqlDetalle = """
            INSERT INTO detalle_factura (id_factura, id_producto, cantidad, precio_unitario, subtotal)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConexionBD.conectar()) {
            conn.setAutoCommit(false);

            int idFacturaGenerada = 0;

            try (PreparedStatement psFactura = conn.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS)) {
                psFactura.setInt(1, factura.getIdCliente());
                psFactura.setDouble(2, factura.calcularTotal());
                psFactura.executeUpdate();

                try (ResultSet keys = psFactura.getGeneratedKeys()) {
                    if (keys.next()) {
                        idFacturaGenerada = keys.getInt(1);
                    }
                }
            }

            try (PreparedStatement psDetalle = conn.prepareStatement(sqlDetalle)) {
                for (DetalleFactura detalle : factura.getDetalles()) {
                    psDetalle.setInt(1, idFacturaGenerada);
                    psDetalle.setInt(2, detalle.getIdProducto());
                    psDetalle.setInt(3, detalle.getCantidad());
                    psDetalle.setDouble(4, detalle.getPrecioUnitario());
                    psDetalle.setDouble(5, detalle.getSubtotal());
                    psDetalle.executeUpdate();
                }
            }

            conn.commit();
            System.out.println("Factura creada correctamente.");

        } catch (Exception e) {
            System.out.println("Error al crear la factura: " + e.getMessage());
        }
    }

    public void listarFacturas() {
        String sql = """
            SELECT f.id_factura,
                   f.fecha,
                   f.total,
                   c.nombre || ' ' || c.apellido AS cliente
            FROM factura f
            JOIN cliente c ON f.id_cliente = c.id_cliente
            ORDER BY f.id_factura
        """;

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Factura #" + rs.getInt("id_factura") +
                    " | Cliente: " + rs.getString("cliente") +
                    " | Fecha: " + rs.getTimestamp("fecha") +
                    " | Total: " + rs.getDouble("total")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al listar facturas: " + e.getMessage());
        }
    }

    public void listarDetalleFactura() {
        String sql = """
            SELECT f.id_factura,
                   c.nombre || ' ' || c.apellido AS cliente,
                   p.nombre AS producto,
                   d.cantidad,
                   d.precio_unitario,
                   d.subtotal
            FROM detalle_factura d
            JOIN factura f ON d.id_factura = f.id_factura
            JOIN cliente c ON f.id_cliente = c.id_cliente
            JOIN producto p ON d.id_producto = p.id_producto
            ORDER BY f.id_factura, d.id_detalle
        """;

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    "Factura #" + rs.getInt("id_factura") +
                    " | Cliente: " + rs.getString("cliente") +
                    " | Producto: " + rs.getString("producto") +
                    " | Cantidad: " + rs.getInt("cantidad") +
                    " | P/U: " + rs.getDouble("precio_unitario") +
                    " | Subtotal: " + rs.getDouble("subtotal")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al listar detalle de facturas: " + e.getMessage());
        }
    }
}