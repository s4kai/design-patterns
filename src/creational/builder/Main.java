package creational.builder;

public class Main {
    public static void main(String[] args) {

        // Creating a sandwich step by step
        Sandwich sandwich = new Sandwich.Builder()
                .bread("Whole Grain")
                .meat("Turkey")
                .cheese("Swiss")
                .salad(true)
                .sauce(false)
                .build();

        sandwich.show();
    }
}
