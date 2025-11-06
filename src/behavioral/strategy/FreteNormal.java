package behavioral.strategy;

public class FreteNormal implements FreteStrategy {
    @Override
    public double calcular(double peso, double distancia) {
        return peso * 0.5 + distancia * 0.1;
    }
}