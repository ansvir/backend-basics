package com.ansvir.backendbasics.topics.oop.gof.creational.builder;

// removes "telescopic" constructor, allowing to omit any amount of optional fields, filling required fields
// "telescopic" constructor - that reuses parameters:
// Pizza(String dough, String sauce, String cheese)
// Pizza(String dough, String sauce, String cheese, boolean pepperoni)
// Pizza(String dough, String sauce, String cheese, boolean pepperoni, boolean mushrooms)
// ...
public class Pizza {
    private final String dough;
    private final String sauce;
    private final String cheese;
    private final boolean pepperoni;
    private final boolean mushrooms;

    // Private constructor, accessible only by the Builder
    private Pizza(Builder builder) {
        this.dough = builder.dough;
        this.sauce = builder.sauce;
        this.cheese = builder.cheese;
        this.pepperoni = builder.pepperoni;
        this.mushrooms = builder.mushrooms;
    }

    // Getters
    public String getDough() { return dough; }
    public String getSauce() { return sauce; }
    public String getCheese() { return cheese; }
    public boolean hasPepperoni() { return pepperoni; }
    public boolean hasMushrooms() { return mushrooms; }

    // Optional: a toString() method for easy printing
    @Override
    public String toString() {
        return "Pizza with: " + dough + ", " + sauce + ", " + cheese + 
               (pepperoni ? ", pepperoni" : "") + 
               (mushrooms ? ", mushrooms" : "");
    }

    // 2. Create the static nested Builder class
    public static class Builder {
        private final String dough; // this is required field
        private final String sauce; // this is required field
        private final String cheese; // this is required field
        private boolean pepperoni = false; // and this is optional
        private boolean mushrooms = false; // this is optional

        public Builder(String dough, String sauce, String cheese) {
            this.dough = dough;
            this.sauce = sauce;
            this.cheese = cheese;
        }

        // Methods to set optional parameters, returning the builder itself
        public Builder addPepperoni() {
            this.pepperoni = true;
            return this;
        }

        public Builder addMushrooms() {
            this.mushrooms = true;
            return this;
        }

        // The final build method returns the constructed object
        public Pizza build() {
            return new Pizza(this);
        }
    }
}