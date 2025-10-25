package creational.factory.impl;

import creational.factory.interfaces.Transport;

public class Bike implements Transport {
    public void deliver() {
        System.out.println("Deliver by bike");
    }
}