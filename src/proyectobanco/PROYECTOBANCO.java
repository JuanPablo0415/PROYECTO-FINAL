/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package proyectobanco;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import vista.InterfazInicio;

/**
 *
 * @author juanp
 */
public class PROYECTOBANCO {
/*
    public static Connection conectar() {
        String usuario = "pablo";
        String contrasena = "#3Programacion3";
        String url = "jdbc:mysql://72.167.84.254/banco";

        Connection con = null;
        try {
            con = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("conexion correcta");
        } catch (Exception e) {
            System.out.println("Conexión incorrecta");
        }
        return con;

    }*/

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        InterfazInicio inter=new InterfazInicio();
        inter.setVisible(true);
        
        /*Connection con = conectar();
        String query = "";
        try {

            //este tipo de consulta es para insertar, editar y eliminar
            //query = "INSERT INTO clientes (id, nombre, apellido, telefono, ciudad, ncuenta, saldo, estado) VALUES (NULL, 'Celia', 'Bokuru', '3215986235', 'Chigorodo', 123456, 500000, 0);";
            //query = "UPDATE clientes SET nombre='Cecilia', apellido= 'Mosquera' WHERE telefono='3215986235';";
            query="DELETE FROM clientes WHERE id=13;";
            System.out.println(query);
            PreparedStatement ps = con.prepareStatement(query);
            ps.executeUpdate();
            
            

            System.out.println("Consulta correcta");
        } catch (SQLException ex) {
            System.out.println("Error en el sql");

        }*/

    }//fin del main

}//fin de la clase
