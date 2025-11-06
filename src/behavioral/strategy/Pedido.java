package behavioral.strategy;

public class Pedido {
    private final double peso;
    private final double distancia;
    private FreteStrategy freteStrategy;
    
    public Pedido(double peso, double distancia) {
        this.peso = peso;
        this.distancia = distancia;
    }
    
    public void setFreteStrategy(FreteStrategy freteStrategy) {
        this.freteStrategy = freteStrategy;
    }
    
    public double calcularFrete() {
        return freteStrategy.calcular(peso, distancia);
    }
}