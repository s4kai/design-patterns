package structural.composite;

import java.util.ArrayList;
import java.util.List;

// Composite - Equipe que pode conter funcionários e sub-equipes
public class Team implements Employee {
    private final String teamName;
    private final List<Employee> employees = new ArrayList<>();
    
    public Team(String teamName) {
        this.teamName = teamName;
    }
    
    @Override
    public void showDetails() {
        System.out.println("=== " + teamName + " ===");
        for (Employee employee : employees) {
            employee.showDetails();
        }
    }
    
    @Override
    public double getSalary() {
        return employees.stream().mapToDouble(Employee::getSalary).sum();
    }
    
    @Override
    public void addEmployee(Employee employee) {
        employees.add(employee);
    }
    
    @Override
    public void removeEmployee(Employee employee) {
        employees.remove(employee);
    }
}