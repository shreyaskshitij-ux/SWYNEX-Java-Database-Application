package com.swynex.database;

import java.sql.Connection;

public class TestConnection 
{
    public static void main(String[] args)
    {
        Connection connection = DBConnection.getConnection();
        if (connection != null) 
        {
            System.out.println("Connection Test Passed!");
            try 
            {
                connection.close();
                System.out.println("Connection Closed Successfully!");
            } 
            catch (Exception e)
            {
                e.printStackTrace();
            }

        } 
        else 
          {
            System.out.println("Connection Test Failed!");
        }
    }
}