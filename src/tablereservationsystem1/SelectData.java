/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablereservationsystem1;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author NIRO
 */
public class SelectData {
    public static ResultSet select(String sql){
       //String sql  
              // = "SELECT *FROM customersDetails WHERE nic='"+nic+"' AND password='"+password+"'";
        try {
            Connection conn = Connect.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            //ResultSet rs2 = stmt.executeQuery(sql);
            return rs;
            
          
            
            } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,e);
            return null;
        }
    }
}
