package behavioral.strategy;

public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(2.5, 100);
        
        // Frete normal
        pedido.setFreteStrategy(new FreteNormal());
        System.out.println("Frete Normal: R$ " + pedido.calcularFrete());
        
        // Frete expresso
        pedido.setFreteStrategy(new FreteExpresso());
        System.out.println("Frete Expresso: R$ " + pedido.calcularFrete());
        
        // Frete grátis (promoção)
        pedido.setFreteStrategy(new FreteGratis());
        System.out.println("Frete Grátis: R$ " + pedido.calcularFrete());
    }
}