/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package week_2_jar;

import id.ac.polban.employee.model.Departement;
import id.ac.polban.employee.model.Employee;
import id.ac.polban.employee.model.EmploymentType;
import id.ac.polban.employee.service.EmployeeServices;

/**
 *
 * @author HAAFIZ
 */
public class Week_2_jar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Departement webDev = new Departement("FrontEnd");
        EmploymentType magang = new EmploymentType("Magang");
        Employee saya = new Employee(1, "Haafiz", webDev, magang, 15000);
        
        EmployeeServices service = new EmployeeServices();
        
        service.addEmployee(saya);
        
        service.raiseSalary(1, 50);
        
        printEmployee(service.getEmployee(1));
    }
    
    private static void printEmployee(Employee emp) {
        if (emp != null) {
            System.out.println(
                "ID: " + emp.getId() +
                ", Nama: " + emp.getName() +
                ", Dept: " + emp.getDepartment().getName() +
                ", Type: " + emp.getType().getType() +
                ", Salary: " + emp.getSalary()
            );
        }
    }
    
}
