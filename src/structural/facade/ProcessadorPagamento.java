package structural.facade;

public class ProcessadorPagamento {
    private final ValidadorCartao validador = new ValidadorCartao();
    private final ServicoAntiFraude antiFraude = new ServicoAntiFraude();
    private final GatewayPagamento gateway = new GatewayPagamento();
    private final NotificacaoEmail notificacao = new NotificacaoEmail();
    
    public void processarCompra(String cartao, String cpf, double valor, String email) {
        System.out.println("=== Iniciando processamento de pagamento ===");
        
        if (!validador.validar(cartao)) {
            System.out.println("❌ Cartão inválido");
            return;
        }
        
        if (!antiFraude.verificar(cpf, valor)) {
            System.out.println("❌ Transação bloqueada - suspeita de fraude");
            return;
        }
        
        String transacaoId = gateway.processar(valor);
        notificacao.enviar(email, transacaoId);
        
        System.out.println("✅ Pagamento aprovado!");
    }
}