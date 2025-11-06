package behavioral.strategy;

public class FreteExpresso implements FreteStrategy {
    @Override
    public double calcular(double peso, double distancia) {
        return (peso * 0.8 + distancia * 0.2) * 1.5;
    }
}