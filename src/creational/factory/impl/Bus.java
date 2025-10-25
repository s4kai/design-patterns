package creational.factory.impl;

import creational.factory.interfaces.Transport;

public class Bus implements Transport {
    public void deliver() {
        System.out.println("Deliver by bus");
    }
}