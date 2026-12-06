
package com.swynex.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection
  {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521/FREE";
    private static final String USERNAME = "BATCH57";
    private static final String PASSWORD = System.getenv("DB_PASSWORD");
    public static Connection getConnection() 
    {
        try
        {
            if (PASSWORD == null || PASSWORD.isBlank()) 
            {
                System.out.println("Database password not configured!");
                return null;
            }
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);

            System.out.println("Database Connected Successfully!");
            return connection;

        } 
        catch (SQLException e) 
            {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
