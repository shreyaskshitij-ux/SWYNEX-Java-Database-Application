
package com.swynex.database.model;

import java.sql.Date;

public class Employee 
{
    private int empId;
    private String empName;
    private String email;
    private String department;
    private double salary;
    private Date joiningDate;

    public Employee() 
     {
    	
    }

    public Employee(int empId, String empName, String email, String department, double salary, Date joiningDate) 
       {
        this.empId = empId;
        this.empName = empName;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public int getEmpId() 
        {
        return empId;
    }
    public void setEmpId(int empId) 
      {
        this.empId = empId;
      }
    public String getEmpName() 
       {
        return empName;
    }
    public void setEmpName(String empName) 
      {
        this.empName = empName;
    }
    public String getEmail()
    {
        return email;
      }
    public void setEmail(String email) 
       {
        this.email = email;
    }
    public String getDepartment() 
    {
        return department;
     }

    public void setDepartment(String department) 
      {
        this.department = department;
    }
    public double getSalary() 
       {
        return salary;
    }
    public void setSalary(double salary) 
      {
        this.salary = salary;
    }
    public Date getJoiningDate() 
       {
        return joiningDate;
    }
    public void setJoiningDate(Date joiningDate)
       {
        this.joiningDate = joiningDate;
    }
}
