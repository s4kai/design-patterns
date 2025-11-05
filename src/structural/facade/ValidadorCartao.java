package structural.facade;

public class ValidadorCartao {
    public boolean validar(String numero) {
        String mascara = numero.length() >= 4 ? numero.substring(0, 4) + "****" : numero + "****";
        System.out.println("Validando cartão: " + mascara);
        return numero.length() == 16;
    }
}