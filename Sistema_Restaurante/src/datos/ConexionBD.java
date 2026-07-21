/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package datos;
import java.sql.*;
/**
 *
 * @author yarie
 */
public class ConexionBD {
    static String url = "jdbc:mysql://localhost:3306/restaurante";
    static String user = "root";
    static String pass = ""; // Agregar contraseña
    
    public static Connection conectar(){
        Connection con = null;
        try
        {
        con = DriverManager.getConnection(url, user, pass);
            System.out.println("Conexion exitosa");
                    
        }catch(SQLException e)
        {
            e.printStackTrace(); // Muestra el error de conexión
        }
        
        return con;
    }
    
}
