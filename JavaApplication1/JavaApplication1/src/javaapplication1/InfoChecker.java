package javaapplication1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class InfoChecker {
    private String id;
    private String password;
    private String role;

    public InfoChecker(String id, String password, String role) {
        this.id = id;
        this.password = password;
        this.role = role;
    }
    
    
    public boolean CheckAdminValidity(){
        
        
        return true;
    }
    
    public boolean CheckValidity(String role) {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        try {
            // Hash the password before checking
           

            // Use your custom DBConnection class
            DBConnection db = new DBConnection();
            conn = db.getDB();
            
            String query = "";
            if(role.equalsIgnoreCase("Admin")){
                query = "SELECT * FROM admin WHERE username = ? AND password = ? AND role = ?";
              
            }
            if(role.equals("Donor") || role.equals("Patient"))
            {
                query = "SELECT * FROM users WHERE username = ? AND password = ? AND role = ?";
            }
            pst = conn.prepareStatement(query);
            pst.setString(1, id);
            pst.setString(2, password);
            pst.setString(3, role);

            rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("Login successful! Welcome, " + id);
                return true;
            } else {
                System.out.println("Invalid login ID, password, or role.");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                System.out.println("Error closing resources: " + ex.getMessage());
            }
        }
    }

    
}
