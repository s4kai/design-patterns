package behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class DeliveryOrder implements Subject {
    private final List<Observer> observers = new ArrayList<>();
    private final String orderId;
    private String status;
    
    public DeliveryOrder(String orderId) {
        this.orderId = orderId;
        this.status = "Pedido confirmado";
    }
    
    @Override
    public void addObserver(Observer observer) {
        observers.add(observer);
    }
    
    @Override
    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }
    
    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(status, orderId);
        }
    }
    
    public void updateStatus(String newStatus) {
        this.status = newStatus;
        notifyObservers();
    }
    
    public String getOrderId() {
        return orderId;
    }
}