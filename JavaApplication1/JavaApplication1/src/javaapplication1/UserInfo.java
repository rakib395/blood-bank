package javaapplication1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserInfo {
    private String id;
    private String username;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private String email;
    private String dob;// date of birth
    private String bloodGroup;
    private String age;
    private String role;
    private String status;  // approved, pending, etc.

    private Information info;

    
    private String who;
    public UserInfo(Information info) {
        this.info = info;
        getAllTheUserData();
    }
    public UserInfo(){
        
    }
    public UserInfo(String role) throws SQLException {
        this.who = role;
        getAllData();
    }

    public void getAllData() throws SQLException{
        
        String query = "";
        if(who.equals("Admin")){
             getAdminData();
        }
        else if(who.equals("Donor")){
            getDonorData();
             // get Donor data
        }
        else if(who.equals("Patient")){
             // get Patient data
             getPatientData();
        }
        
    }
    
    private void getPatientData() throws SQLException {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        DBConnection db = new DBConnection();
        conn = db.getDB();

        String sql = "SELECT id, username, first_name, last_name, phone, address, email, dob, blood_group, age, role, status FROM users WHERE role = 'Patient'";

        try {
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                id = rs.getString("id");
                username = rs.getString("username");
                firstName = rs.getString("first_name");
                lastName = rs.getString("last_name");
                phone = rs.getString("phone");
                address = rs.getString("address");
                email = rs.getString("email");
                dob = rs.getString("dob");
                bloodGroup = rs.getString("blood_group");
                age = rs.getString("age");
                role = rs.getString("role");
                status = rs.getString("status");

                // Example: print or use the data
                System.out.println("Donor: " + firstName + " " + lastName + " | Status: " + status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        }
    }

    
    private void getDonorData() throws SQLException {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        DBConnection db = new DBConnection();
        conn = db.getDB();

        String sql = "SELECT id, username, first_name, last_name, phone, address, email, dob, blood_group, age, role, status FROM users WHERE role = 'Donor'";

        try {
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                id = rs.getString("id");
                username = rs.getString("username");
                firstName = rs.getString("first_name");
                lastName = rs.getString("last_name");
                phone = rs.getString("phone");
                address = rs.getString("address");
                email = rs.getString("email");
                dob = rs.getString("dob");
                bloodGroup = rs.getString("blood_group");
                age = rs.getString("age");
                role = rs.getString("role");
                status = rs.getString("status");

                // Example: print or use the data
                System.out.println("Donor: " + firstName + " " + lastName + " | Status: " + status);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        }
    }

    
    private void getAdminData() throws SQLException {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        DBConnection db = new DBConnection();
        conn = db.getDB();

        String sql = "SELECT id, username, first_name, last_name, phone, address, email, dob, blood_group, age, role FROM admin";

        try {
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();

            while (rs.next()) {
                id = rs.getString("id");
                username = rs.getString("username");
                firstName = rs.getString("first_name");
                lastName = rs.getString("last_name");
                phone = rs.getString("phone");
                address = rs.getString("address");
                email = rs.getString("email");
                dob = rs.getString("dob");
                bloodGroup = rs.getString("blood_group");
                age = rs.getString("age");
                role = rs.getString("role");

                // You can process or print the data here as needed
                System.out.println("Admin: " + username + " | " + firstName + " " + lastName);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            throw e;
        } finally {
            if (rs != null) rs.close();
            if (pst != null) pst.close();
            if (conn != null) conn.close();
        }
    }


    // Loads user data from DB based on info's id, password, and role
    public boolean getAllTheUserData() {
        Connection conn = null;
        PreparedStatement pst = null;
        ResultSet rs = null;

        String userName = info.getID();
        String password = info.getPassword();
        String role = info.getRole();

        try {
            DBConnection db = new DBConnection();
            conn = db.getDB();

            // Hash password before checking - assuming you use hashed passwords
            
            String sql = "";
            if(role.equalsIgnoreCase("Admin")){
             
                sql = "SELECT first_name, last_name, username, phone, address, email, role " +
                         "FROM admin WHERE username = ? AND password = ? AND role = ?";
               
            }
            else if(role.equals("Donor") || role.equals("Patient")){
                
                sql = "SELECT first_name, last_name, username, phone, address, email, role, status " +
                     "FROM users WHERE username = ? AND password = ? AND role = ? AND status = 'approved'";
            }
            pst = conn.prepareStatement(sql);
            pst.setString(1, userName);
            pst.setString(2, password);
            pst.setString(3, role);

            rs = pst.executeQuery();

            if (rs.next()) {
                this.firstName = rs.getString("first_name");
                this.lastName = rs.getString("last_name");
                this.username = rs.getString("username");
                this.phone = rs.getString("phone");
                this.address = rs.getString("address");
                this.email = rs.getString("email");
                this.role = rs.getString("role");
                if(role.equalsIgnoreCase("Admin")){
                    this.status = " ";
                }else if(role.equals("Donor") || role.equals("Patient")){
                    this.status = rs.getString("status");
                }
                return true;  // user found
            } else {
                return false; // no matching user found
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (rs != null) rs.close();
                if (pst != null) pst.close();
                if (conn != null) conn.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
    }

    // You can reuse the same password hashing method from before:
//    private String hashPassword(String password) {
//        try {
//            java.security.MessageDigest md = java.security.MessageDigest.getInstance("SHA-256");
//            byte[] hashedBytes = md.digest(password.getBytes());
//            StringBuilder sb = new StringBuilder();
//            for (byte b : hashedBytes) {
//                sb.append(String.format("%02x", b));
//            }
//            return sb.toString();
//        } catch (java.security.NoSuchAlgorithmException e) {
//            e.printStackTrace();
//            return password; // fallback, not secure
//        }
//    }
    
    
        // Getters and setters for fields
    public String getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getDob() {
        return dob;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getAge() {
        return age;
    }

    public String getRole() {
        return role;
    }

    public String getStatus() {
        return status;
    }

    
    
    
    
    
    
    
    
    
    
    
}
