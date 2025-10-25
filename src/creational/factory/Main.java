package creational.factory;

import creational.factory.impl.TransportFactory;
import creational.factory.interfaces.Transport;

public class Main {

    public static void main(String[] args) {
        Transport transport = TransportFactory.createTransport("bus");
        transport.deliver();
    }
}
