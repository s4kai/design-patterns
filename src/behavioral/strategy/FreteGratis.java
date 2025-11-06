package behavioral.strategy;

public class FreteGratis implements FreteStrategy {
    @Override
    public double calcular(double peso, double distancia) {
        return 0.0;
    }
}