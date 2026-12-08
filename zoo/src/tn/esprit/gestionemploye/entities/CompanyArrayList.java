package tn.esprit.gestionemploye.entities;

import tn.esprit.gestionemploye.interfaces.IGestion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

// Prosit 9 - implements IGestion using an ArrayList
public class CompanyArrayList implements IGestion<Employee> {

    private List<Employee> employees = new ArrayList<>();

    @Override
    public void addEmployee(Employee e) {
        employees.add(e);
    }

    // Search by last name
    @Override
    public boolean searchEmployee(String name) {
        for (Employee e : employees) {
            if (e.getLastName().equals(name)) {
                return true;
            }
        }
        return false;
    }

    // Search by object: contains() uses the redefined equals (id + name)
    @Override
    public boolean searchEmployee(Employee e) {
        return employees.contains(e);
    }

    // remove() also uses equals
    @Override
    public void deleteEmployee(Employee e) {
        employees.remove(e);
    }

    @Override
    public void displayEmployee() {
        for (Employee e : employees) {
            System.out.println(e);
        }
    }

    // Comparable: Collections.sort uses Employee.compareTo (by id)
    @Override
    public void sortEmployeeById() {
        Collections.sort(employees);
    }

    // Comparator: by department name, then by grade when the department is the same
    @Override
    public void sortEmployeeByDepartementNameAndGrade() {
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                int result = e1.getDepartmentName().compareTo(e2.getDepartmentName());
                if (result == 0) {
                    result = Integer.compare(e1.getGrade(), e2.getGrade());
                }
                return result;
            }
        });
    }
}
