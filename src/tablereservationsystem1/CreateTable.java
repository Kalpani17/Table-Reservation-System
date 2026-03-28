/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tablereservationsystem1;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author NIRO
 */
public class CreateTable {
    public static void createCustomerTable() {
// SQL statement for creating a new table
        String sql = "CREATE TABLE IF NOT EXISTS customerDetailTable(\n" + 
                        "id integer PRIMARY KEY AUTOINCREMENT,\n" +
                        " name text NOT NULL,\n" +
                        " email text,\n" +
                " nic text NOT NULL,\n" +
                " telNo text,\n" +
                " address text,\n" +
                " password text\n"
                        + ");";
        try {
            Connection conn = Connect.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    
    public static void createNewTable(){
        
        String sql = "CREATE TABLE IF NOT EXISTS TablesssDetails(\n" +
                " id integer PRIMARY KEY AUTOINCREMENT,\n" +
                " name text NOT NULL,\n" +
                " email text,\n" +
                " nic text NOT NULL,\n" +
                " telNo text,\n" +
                " tableNo text,\n" +
                " date_from text,\n" +
                 "date_to text,\n" +
                " time_from text,\n" +
                "time_to text,\n" +
                "amount text\n"
                + ");";
        try{
            Connection conn = Connect.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    } 
        
    public static void createNewTable2(){   
        
        String sql = "CREATE TABLE IF NOT EXISTS tableData(\n" +
                " id integer PRIMARY KEY AUTOINCREMENT,\n" +
                " tableNo text\n"  
                + ");";
         try{
            Connection conn = Connect.getConnection();
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            
        } catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        createCustomerTable();
        createNewTable();
       createNewTable2();
    }
}
