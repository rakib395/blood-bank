/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication1;

/**
 *
 * @author Administrator
 */
class Information {
    private String ID;
    private String password;
    private String role;
    
    public Information(){
        
    }
    public void setID(String id){
        this.ID = id;
    }
    public void setRole(String role){
        this.role = role;
    }
    public String getRole(){
        return this.role;
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public String getID(){
       return this.ID;
    }
    
    public String getPassword(){
        return this.password;
    }
    
    
    
    
}
