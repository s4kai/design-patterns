package structural.composite;

public class Main {
    public static void main(String[] args) {
        // Funcionários individuais
        Employee dev1 = new Developer("João", 8000);
        Employee dev2 = new Developer("Maria", 9000);
        Employee dev3 = new Developer("Pedro", 7500);
        Employee dev4 = new Developer("Ana", 8500);
        
        // Equipe de Frontend
        Team frontendTeam = new Team("Equipe Frontend");
        frontendTeam.addEmployee(dev1);
        frontendTeam.addEmployee(dev2);
        
        // Equipe de Backend
        Team backendTeam = new Team("Equipe Backend");
        backendTeam.addEmployee(dev3);
        backendTeam.addEmployee(dev4);
        
        // Departamento de TI (contém as duas equipes)
        Team itDepartment = new Team("Departamento de TI");
        itDepartment.addEmployee(frontendTeam);
        itDepartment.addEmployee(backendTeam);
        
        // Exibir estrutura completa
        itDepartment.showDetails();
        System.out.println("Custo total do departamento: R$ " + itDepartment.getSalary());
    }
}