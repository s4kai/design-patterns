package creational.builder;

public class Sandwich {
    // Attributes
    private final String bread;
    private final String meat;
    private final String cheese;
    private final boolean salad;
    private final boolean sauce;

    // Private constructor (only Builder can create)
    private Sandwich(Builder builder) {
        this.bread = builder.bread;
        this.meat = builder.meat;
        this.cheese = builder.cheese;
        this.salad = builder.salad;
        this.sauce = builder.sauce;
    }

    // Nested static Builder class
    public static class Builder {
        private String bread;
        private String meat;
        private String cheese;
        private boolean salad;
        private boolean sauce;

        public Builder bread(String bread) {
            this.bread = bread;
            return this; // enables chaining
        }

        public Builder meat(String meat) {
            this.meat = meat;
            return this;
        }

        public Builder cheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder salad(boolean salad) {
            this.salad = salad;
            return this;
        }

        public Builder sauce(boolean sauce) {
            this.sauce = sauce;
            return this;
        }

        public Sandwich build() {
            return new Sandwich(this);
        }
    }

    // Just for demonstration
    public void show() {
        System.out.println("Sandwich with: ");
        System.out.println("- Bread: " + bread);
        System.out.println("- Meat: " + meat);
        System.out.println("- Cheese: " + cheese);
        System.out.println("- Salad: " + (salad ? "Yes" : "No"));
        System.out.println("- Sauce: " + (sauce ? "Yes" : "No"));
    }
}
