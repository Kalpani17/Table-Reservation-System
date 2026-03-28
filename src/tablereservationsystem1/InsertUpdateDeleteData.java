/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablereservationsystem1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author NIRO
 */
public class InsertUpdateDeleteData {
    public static void insertCustomer(String name, String email, String nic ,String telNo, String address, String password ) {
            String sql
                    = "INSERT INTO customerDetailTable(name, email, nic , telNo, address, password) VALUES(?,?,?,?,?,?)";
            try {
                Connection conn = Connect.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, nic);
                pstmt.setString(4, telNo);
                pstmt.setString(5, address);
                pstmt.setString(6, password);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
        }
    
    public static void insertTable(String name, String email,String nic,String telNo,String tableNo,String date_from,String date_to,String time_from,String time_to,String amount) {
        
        String sql 
                = "INSERT INTO TablesssDetails( name,email,nic,telNo, tableNo, date_from , date_to, time_from, time_to, amount) VALUES(?,?,?,?,?,?,?,?,?,?)";
        try {
                Connection conn = Connect.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, name);
                pstmt.setString(2, email);
                pstmt.setString(3, nic);
                pstmt.setString(4, telNo);
                pstmt.setString(5, tableNo);
                pstmt.setString(6, date_from);
                pstmt.setString(7, date_to);
                pstmt.setString(8, time_from);
                pstmt.setString(9, time_to);
                 pstmt.setString(10, amount);
                pstmt.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
    }
    
    public static void insertTable2(String tableNo){
        
        
            String sql
                    = "INSERT INTO tableData(tableNo) VALUES(?)";
            try {
                Connection conn = Connect.getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql);
                pstmt.setString(1, tableNo);
               
                pstmt.executeUpdate();
            } catch (SQLException e) {
                System.out.println(e.getMessage());
            }
    }
}
