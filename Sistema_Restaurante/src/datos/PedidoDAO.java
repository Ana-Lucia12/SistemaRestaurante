/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Pedido;

/**
 *
 * @author yarie
 */
//Operaciones CRUD
public class PedidoDAO {
    
    //Agregar pedido
    public void agregar(Pedido pedido) {

        String sql = "INSERT INTO pedido VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
            PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, pedido.getCodigo());
            ps.setString(2, pedido.getCliente());
            ps.setString(3, pedido.getPlatillo());
            ps.setInt(4, pedido.getCantidad());
            ps.setString(5, pedido.getEstado());
            ps.setDouble(6, pedido.getTotal());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }   
    
    //Listar pedido
    public List<Pedido> listar() {

        List<Pedido> lista = new ArrayList<>();

        String sql = "SELECT * FROM pedido";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Pedido pedido = new Pedido(
                        rs.getString("codigo"),
                        rs.getString("cliente"),
                        rs.getString("platillo"),
                        rs.getInt("cantidad"),
                        rs.getString("estado"),
                        rs.getDouble("total")
                );
                lista.add(pedido);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
    
    //Buscar peido por código
    public Pedido buscarPorCodigo(String codigo) {

        String sql = "SELECT * FROM pedido WHERE codigo = ?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Pedido(
                        rs.getString("codigo"),
                        rs.getString("cliente"),
                        rs.getString("platillo"),
                        rs.getInt("cantidad"),
                        rs.getString("estado"),
                        rs.getDouble("total")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    //Actualizar pedido
    public void actualizar(Pedido pedido) {

    String sql = "UPDATE pedido SET cliente=?, platillo=?, cantidad=?, estado=?, total=? WHERE codigo=?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, pedido.getCliente());
            ps.setString(2, pedido.getPlatillo());
            ps.setInt(3, pedido.getCantidad());
            ps.setString(4, pedido.getEstado());
            ps.setDouble(5, pedido.getTotal());
            ps.setString(6, pedido.getCodigo());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    //Eliminar pedido
    public void eliminar(String codigo) {

    String sql = "DELETE FROM pedido WHERE codigo=?";

        try (Connection conn = ConexionBD.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
