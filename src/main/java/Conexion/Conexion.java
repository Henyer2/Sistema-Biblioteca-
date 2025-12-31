package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class Conexion {
    Connection conexion = null;
    
    String usuario = "sqluser";
    String contrasena = "root";
    String db = "ExamenSI";
    String ip = "localhost";
    String puerto = "1433";
    
    public Connection obtenerConexion() {
        try{
            String cadena = "jdbc:sqlserver://localhost:"+puerto+";"+"databaseName="+db;
            conexion = DriverManager.getConnection(cadena, usuario, contrasena);
            JOptionPane.showMessageDialog(null, "Conexion exitosa");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: "+e.toString());
        }
        return conexion;
    }

}