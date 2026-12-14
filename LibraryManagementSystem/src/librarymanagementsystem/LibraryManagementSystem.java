/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package librarymanagementsystem;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
/**
/**
 *
 * @author USER
 */
public class LibraryManagementSystem {
    
    public Connection connectionDBM(){
        
        String url = "jdbc:mysql://localhost:3306/LibraryManagementSystem";
        String username = "root";
        String password = "1295mukunzi";
        
        
        try{
            Connection connection = DriverManager.getConnection(url, username, password);
            System.out.println("connection succefully");
            return connection;
        }catch(SQLException e){
       
            System.out.println("Error: "+e.getMessage());
            return null;
        }
    }
    
    
    

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
