package com.example.sistemadeinventario.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMySql {
    private final static String URL = "jdbc:mysql://localhost:3306/inventario_db";
    //private final static String URL = "jdbc:mysql://localhost:3307/inventario_db";
    private final static String USER= "root";
    private final static String PASS= "";

    public static Connection getConexion() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASS);
    }
    public static void Desconectar(Connection conexion){
        if(conexion != null){
            try {
                if(!conexion.isClosed()){
                    conexion.close();
                }
            }catch (SQLException e){
                System.out.println("Error al cerrar la conexion: "+e.getMessage());
            }
        }
    }
}