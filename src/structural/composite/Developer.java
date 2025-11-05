package structural.composite;

// Leaf - Funcionário individual
public class Developer implements Employee {
    private String name;
    private double salary;
    
    public Developer(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
    @Override
    public void showDetails() {
        System.out.println("Developer: " + name + " - R$ " + salary);
    }
    
    @Override
    public double getSalary() {
        return salary;
    }
    
    @Override
    public void addEmployee(Employee employee) {
        throw new UnsupportedOperationException("Não pode adicionar funcionário a um desenvolvedor");
    }
    
    @Override
    public void removeEmployee(Employee employee) {
        throw new UnsupportedOperationException("Não pode remover funcionário de um desenvolvedor");
    }
}