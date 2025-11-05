package structural.facade;

public class ServicoAntiFraude {
    public boolean verificar(String cpf, double valor) {
        System.out.println("Verificando transação - CPF: " + cpf + ", Valor: R$" + valor);
        return valor < 5000; // Limite simplificado
    }
}