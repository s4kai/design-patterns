package creational.factory.impl;

import creational.factory.interfaces.Transport;

public class TransportFactory {
    public static Transport createTransport(String type) {
        return switch (type) {
            case "bus" -> new Bus();
            case "car" -> new Car();
            case "bike" -> new Bike();
            default -> throw new IllegalArgumentException("Unknown transport type: " + type);
        };
    }
}
