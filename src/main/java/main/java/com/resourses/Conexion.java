/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main.java.com.resourses;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author Jorge
 */
public class Conexion {
    
    public void conectar(){
        
        String url = "jdbc:sqlserver://localhost:1434;databaseName=JPAPROYECT;encrypt=false";
        String usuario = "sa";
        String password = "SQLServer";

        try {

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");

            System.out.println("Driver SQL Server encontrado");

            Connection conexion = DriverManager.getConnection(
                    url,
                    usuario,
                    password
            );

            System.out.println("¡Conexión exitosa con SQL Server!");

            conexion.close();

        } catch (ClassNotFoundException e) {

            System.out.println("NO SE ENCONTRÓ EL DRIVER:");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("ERROR SQL:");
            e.printStackTrace();
        }
        
    }
}
