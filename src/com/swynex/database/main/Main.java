
package com.swynex.database.main;

import java.sql.Date;
import java.util.List;
import java.util.Scanner;

import com.swynex.database.model.Employee;
import com.swynex.database.service.EmployeeService;

public class Main 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();

        int choice;

        do 
        {
            System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("   SWYNEX EMPLOYEE MANAGEMENT");
            System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee");
            System.out.println("5. Delete Employee");
            System.out.println("6. Exit");
            System.out.println("~~~~~+++~~~~++~~~~~+++~~~~++~~~~~+++~~~~");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) 
            {
    case 1:
           addEmployee(sc, service);
                    break;
                case 2:
                    viewEmployees(service);
                    break;

                case 3:
                    searchEmployee(sc, service);
                    break;

                case 4:
                    updateEmployee(sc, service);
                    break;

                case 5:
                    deleteEmployee(sc, service);
                    break;

                case 6:
                    System.out.println("Thank you for using SWYNEX!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 6);

        sc.close();
    }

    private static void addEmployee(Scanner sc, EmployeeService service)
    {
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        System.out.print("Enter Salary: ");
        double salary = sc.nextDouble();
        sc.nextLine();

        Employee employee = new Employee();
        employee.setEmpName(name);
        employee.setEmail(email);
        employee.setDepartment(department);
        employee.setSalary(salary);

        if (service.addEmployee(employee)) 
        {
            System.out.println("Employee Added Successfully!");
        } 
        else
        {
            System.out.println("Employee Not Added.");
        }
    }

    private static void viewEmployees(EmployeeService service) 
    {
        List<Employee> employees = service.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No Employee Records Found!");
            return;
        }

        System.out.println("\n========== EMPLOYEE RECORDS ==========");

        for (Employee e : employees) {
            System.out.println("ID: " + e.getEmpId());
            System.out.println("Name: " + e.getEmpName());
            System.out.println("Email: " + e.getEmail());
            System.out.println("Department: " + e.getDepartment());
            System.out.println("Salary: " + e.getSalary());
            System.out.println("Joining Date: " + e.getJoiningDate());
            System.out.println("--------------------------------------");
        }
    }

    private static void searchEmployee(Scanner sc, EmployeeService service) 
    {
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee e = service.getEmployeeById(id);

        if (e != null) {
            System.out.println("Employee Found!");
            System.out.println("ID: " + e.getEmpId());
            System.out.println("Name: " + e.getEmpName());
            System.out.println("Email: " + e.getEmail());
            System.out.println("Department: " + e.getDepartment());
            System.out.println("Salary: " + e.getSalary());
        } else {
            System.out.println("Employee Not Found!");
        }
    }

    private static void updateEmployee(Scanner sc, EmployeeService service)
    {
        System.out.print("Enter Employee ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        Employee existing = service.getEmployeeById(id);

        if (existing == null) 
        {
            System.out.println("Employee Not Found!");
            return;
        }

        System.out.print("Enter New Name: ");
        existing.setEmpName(sc.nextLine());

        System.out.print("Enter New Email: ");
        existing.setEmail(sc.nextLine());

        System.out.print("Enter New Department: ");
        existing.setDepartment(sc.nextLine());

        System.out.print("Enter New Salary: ");
        existing.setSalary(sc.nextDouble());
        sc.nextLine();

        if (service.updateEmployee(existing))
           {
            System.out.println("Employee Updated Successfully!");
        } 
        else 
           {
            System.out.println("Employee Update Failed!");
        }
    }

    private static void deleteEmployee(Scanner sc, EmployeeService service) 
        {

        System.out.print("Enter Employee ID to Delete: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (service.deleteEmployee(id)) 
           {
            System.out.println("Employee Deleted Successfully!");
        } 
        else 
           {
            System.out.println("Employee Not Found or Delete Failed!");
        }
    }

	
}
