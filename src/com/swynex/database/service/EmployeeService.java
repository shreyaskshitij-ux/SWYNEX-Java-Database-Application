
package com.swynex.database.service;

import java.util.List;

import com.swynex.database.dao.EmployeeDao;
import com.swynex.database.model.Employee;

public class EmployeeService {

    private EmployeeDao employeeDao = new EmployeeDao();

    public boolean addEmployee(Employee employee) 
    {
        if (employee.getEmpName() == null || employee.getEmpName().trim().isEmpty()) 
           {
            System.out.println("Employee name cannot be empty!");
            return false;
        }
        if (employee.getEmail() == null || !employee.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) 
        {

        	    System.out.println("Invalid email address!");
        	    return false;
        	}

        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty())
          {
            System.out.println("Department cannot be empty!");
            return false;
        }
        if (employee.getSalary() <= 0) 
            {
            System.out.println("Salary must be greater than zero!");
            return false;
        }

        return employeeDao.addEmployee(employee);
    }

    public List<Employee> getAllEmployees() 
       {
        return employeeDao.getAllEmployees();
    }

    public Employee getEmployeeById(int empId) 
            {
        if (empId <= 0)
          {
            System.out.println("Invalid Employee ID!");
            return null;
        }

        return employeeDao.getEmployeeById(empId);
    }

    public boolean updateEmployee(Employee employee)
            {
        if (employee.getEmpId() <= 0) 
      {
            System.out.println("Invalid Employee ID!");
            return false;
        }

        if (employee.getEmpName() == null || employee.getEmpName().trim().isEmpty())
           {
            System.out.println("Employee name cannot be empty!");
            return false;
        }

        if (employee.getEmail() == null || !employee.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) 
        {

        	    System.out.println("Invalid email address!");
        	    return false;
        	}

        if (employee.getDepartment() == null || employee.getDepartment().trim().isEmpty())
            {
            System.out.println("Department cannot be empty!");
            return false;
        }

        if (employee.getSalary() <= 0) 
            {
            System.out.println("Salary must be greater than zero!");
            return false;
        }

        return employeeDao.updateEmployee(employee);
    }

    public boolean deleteEmployee(int empId) 
      {
        if (empId <= 0) {
            System.out.println("Invalid Employee ID!");
            return false;
        }

        return employeeDao.deleteEmployee(empId);
    }
}
