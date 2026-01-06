package co.istad.jdbc.config;

import java.sql.*;

public class DbConfig {

    //Create Singleton object
    private static Connection conn;

    //Invopke Singleton object
    public static Connection getInstance(){
        return  conn;
    }

    //Initialize Singleton object
    public static void init(){
        if(conn == null){
            try {
                //Step 1 : Load Driver
                Class.forName("org.postgresql.Driver");
                //Step 2 : Establish Connection
                String url = "jdbc:postgresql://localhost:5432/a01_a1";
                String user = "postgres";
                String password = "04182022";
                conn = DriverManager.getConnection(url,user,password);
            }catch (ClassNotFoundException e){
                System.out.println("Class Not Found  : " + e.getMessage());
            }catch (SQLException e){
                System.out.println("SQL Exception : " + e.getMessage());
            }
        }else {
            System.out.println("Connection Already Init");
        }
    }

}
