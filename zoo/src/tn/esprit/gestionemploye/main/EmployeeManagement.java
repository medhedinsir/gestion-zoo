package tn.esprit.gestionemploye.main;

import tn.esprit.gestionemploye.entities.CompanyArrayList;
import tn.esprit.gestionemploye.entities.Employee;

// Prosit 9 - tests
public class EmployeeManagement {

    public static void main(String[] args) {

        CompanyArrayList company = new CompanyArrayList();

        Employee e1 = new Employee(3, "Ben Ali", "Sami", "IT", 2);
        Employee e2 = new Employee(1, "Trabelsi", "Amira", "RH", 3);
        Employee e3 = new Employee(5, "Gharbi", "Youssef", "IT", 1);
        Employee e4 = new Employee(2, "Mansour", "Leila", "Finance", 4);
        Employee e5 = new Employee(4, "Jaziri", "Omar", "RH", 1);
        Employee empty = new Employee(); // constructor without parameters
        empty.setId(6);
        empty.setLastName("Haddad");
        empty.setFirstName("Nour");
        empty.setDepartmentName("Finance");
        empty.setGrade(2);

        company.addEmployee(e1);
        company.addEmployee(e2);
        company.addEmployee(e3);
        company.addEmployee(e4);
        company.addEmployee(e5);
        company.addEmployee(empty);

        System.out.println("===== All employees =====");
        company.displayEmployee();

        System.out.println("\n===== Search =====");
        System.out.println("Search 'Gharbi': " + company.searchEmployee("Gharbi"));       // true
        System.out.println("Search 'Karray': " + company.searchEmployee("Karray"));       // false
        Employee sameAsE2 = new Employee(1, "Trabelsi", "Other", "IT", 9);
        System.out.println("Search object (id 1, Trabelsi): " + company.searchEmployee(sameAsE2)); // true (equals)

        System.out.println("\n===== equals =====");
        System.out.println("e2 equals sameAsE2? " + e2.equals(sameAsE2)); // true
        System.out.println("e1 equals e3? " + e1.equals(e3));             // false

        System.out.println("\n===== Delete e5 =====");
        company.deleteEmployee(e5);
        company.displayEmployee();

        System.out.println("\n===== Sort by id (Comparable) =====");
        company.sortEmployeeById();
        company.displayEmployee();

        System.out.println("\n===== Sort by department then grade (Comparator) =====");
        company.sortEmployeeByDepartementNameAndGrade();
        company.displayEmployee();
    }
}
