package structural.facade;

public class GatewayPagamento {
    public String processar(double valor) {
        String transacaoId = "TXN" + System.currentTimeMillis();
        System.out.println("Processando pagamento de R$" + valor + " - ID: " + transacaoId);
        return transacaoId;
    }
}