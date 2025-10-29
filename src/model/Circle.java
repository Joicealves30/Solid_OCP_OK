package model;

public class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * Math.pow(radius, 2);
    }

    @Override
    public String getAreaDescription() {
        return String.format("Círculo r: %.2f = %.2f", 
            radius, calculateArea());
    }

    // getters e setters
}