/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication1;
import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Administrator
 */
public class BloodBank {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
   
        DBConnection db = new DBConnection(); // create DBConnection object
        try {
            Connection con = db.getDB(); // get database connection
            System.out.println("Connected to database successfully!");

            // Now call your HomePage (UI) class
            new HomePage();

        } catch (SQLException ex) {
            System.out.println("Database connection failed: " + ex.getMessage());
        }
              
    }
}
