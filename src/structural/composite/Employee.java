package structural.composite;

// Component - Interface comum
public interface Employee {
    void showDetails();
    double getSalary();
    void addEmployee(Employee employee);
    void removeEmployee(Employee employee);
}