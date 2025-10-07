/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Administrator
 */

public class DBConnection {
    public Connection con;
    String url ="jdbc:mysql://localhost:3306/bloodbank1";
    String db = "bloodbank";
    String user = "root";
    String pass = "";
    
    public Connection getDB() throws SQLException{
        con = DriverManager.getConnection(url, user, pass);
        return con;
    }
 
}
