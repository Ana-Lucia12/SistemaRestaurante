/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebas;

import datos.ConexionBD;
import datos.PedidoDAO;
import modelo.Pedido;

/**
 *
 * @author yarie
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        // Probando la conexión
        ConexionBD conexion = new ConexionBD();
        conexion.conectar();
        
        //Crear el DAO
        PedidoDAO dao = new PedidoDAO();
        
        Pedido pedido = new Pedido(
            "P0010",
            "Carlos Mora",
            "Casado",
            2,
            "Pendiente",
            12.50
        );

        try {
            dao.agregar(pedido);
            System.out.println("Pedido agregado.");
        } catch (Exception e) {
            System.out.println("No se pudo agregar.");
        }
    }
    
}
