
package com.swynex.database.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.swynex.database.DBConnection;
import com.swynex.database.model.Employee;

public class EmployeeDao 
{
	public boolean addEmployee(Employee employee) 
	{
	    String sql = "INSERT INTO SWYNEX_EMPLOYEE " + "(EMP_NAME, EMAIL, DEPARTMENT, SALARY) " + "VALUES (?, ?, ?, ?)";
	    Connection con = DBConnection.getConnection();
	    if (con == null) {
	        System.out.println("Database connection unavailable!");
	        return false;
	    }

	    try (con;
	         PreparedStatement ps = con.prepareStatement(sql))
	    {
	        ps.setString(1, employee.getEmpName());
	        ps.setString(2, employee.getEmail());
	        ps.setString(3, employee.getDepartment());
	        ps.setDouble(4, employee.getSalary());

	        return ps.executeUpdate() > 0;

	    } 
	    catch (SQLException e) 
	    {
	        if (e.getErrorCode() == 1) 
	        {
	            System.out.println("Error: This email already exists!");
	        } 
	        else 
	        {
	            System.out.println("Error while adding employee: " + e.getMessage());
	        }
	        return false;
	    }
	}
	private Connection getValidConnection() throws SQLException 
	{
	    Connection con = DBConnection.getConnection();
	    if (con == null) 
	    {
	        throw new SQLException("Database connection unavailable!");
	    }

	    return con;
	}
	public java.util.List<Employee> getAllEmployees() 
	{
	    java.util.List<Employee> employees = new java.util.ArrayList<>();
	    String sql = "SELECT * FROM SWYNEX_EMPLOYEE ORDER BY EMP_ID";
	    try (Connection con = getValidConnection();
	         java.sql.Statement st = con.createStatement();
	         java.sql.ResultSet rs = st.executeQuery(sql)) 
	    {
	        while (rs.next()) 
	        {
	            Employee employee = new Employee();
	            employee.setEmpId(rs.getInt("EMP_ID"));
	            employee.setEmpName(rs.getString("EMP_NAME"));
	            employee.setEmail(rs.getString("EMAIL"));
	            employee.setDepartment(rs.getString("DEPARTMENT"));
	            employee.setSalary(rs.getDouble("SALARY"));
	            employee.setJoiningDate(rs.getDate("JOINING_DATE"));

	            employees.add(employee);
	        }

	    }
	    catch (SQLException e) 
	    {
	        System.out.println("Error fetching employees: " + e.getMessage());
	    }

	    return employees;
	}
	public Employee getEmployeeById(int empId) 
	{
	    String sql = "SELECT * FROM SWYNEX_EMPLOYEE WHERE EMP_ID = ?";

	    try (Connection con = getValidConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) 
	    {
	        ps.setInt(1, empId);
	        try (java.sql.ResultSet rs = ps.executeQuery()) 
	        {
	            if (rs.next())
	            {
	                Employee employee = new Employee();

	                employee.setEmpId(rs.getInt("EMP_ID"));
	                employee.setEmpName(rs.getString("EMP_NAME"));
	                employee.setEmail(rs.getString("EMAIL"));
	                employee.setDepartment(rs.getString("DEPARTMENT"));
	                employee.setSalary(rs.getDouble("SALARY"));
	                employee.setJoiningDate(rs.getDate("JOINING_DATE"));
	                return employee;
	            }
	        }

	    } 
	    catch (SQLException e) 
	    {
	        System.out.println("Error searching employee: " + e.getMessage());
	    }
	    return null;
	}

	public boolean updateEmployee(Employee employee) 
	{
	    String sql = "UPDATE SWYNEX_EMPLOYEE SET " + "EMP_NAME = ?, EMAIL = ?, DEPARTMENT = ?, SALARY = ? " + "WHERE EMP_ID = ?";

	    try (Connection con = getValidConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) 
	   {
	        ps.setString(1, employee.getEmpName());
	        ps.setString(2, employee.getEmail());
	        ps.setString(3, employee.getDepartment());
	        ps.setDouble(4, employee.getSalary());
	        ps.setInt(5, employee.getEmpId());

	        return ps.executeUpdate() > 0;

	    } 
	    catch (SQLException e) 
	    {
	        if (e.getErrorCode() == 1) 
	        {
	            System.out.println("Error: This email already exists!");
	        } 
	        else 
	        {
	            System.out.println("Error updating employee: " + e.getMessage());
	        }

	        return false;
	    }
	}
	public boolean deleteEmployee(int empId) 
	{
	    String sql = "DELETE FROM SWYNEX_EMPLOYEE WHERE EMP_ID = ?";

	    try (Connection con = getValidConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) 
	    {
	        ps.setInt(1, empId);
	        return ps.executeUpdate() > 0;
	    } 
	    catch (SQLException e) 
	    {
	        System.out.println("Error deleting employee: " + e.getMessage());
	        return false;
	    }
	}
	
}
