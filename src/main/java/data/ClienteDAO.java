package data;

import config.ConexionBD;
import model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ClienteDAO {

    public void insertar(Cliente cliente) {
        String sql = "INSERT INTO cliente (identificacion, nombre, apellido, correo) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, cliente.getIdentificacion());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getApellido());
            ps.setString(4, cliente.getCorreo());

            ps.executeUpdate();
            System.out.println("Cliente registrado correctamente.");

        } catch (Exception e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
        }
    }

    public void listar() {
        String sql = "SELECT id_cliente, identificacion, nombre, apellido, correo FROM cliente ORDER BY id_cliente";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                    rs.getInt("id_cliente") + " | " +
                    rs.getString("identificacion") + " | " +
                    rs.getString("nombre") + " " +
                    rs.getString("apellido") + " | " +
                    rs.getString("correo")
                );
            }

        } catch (Exception e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
    }
}