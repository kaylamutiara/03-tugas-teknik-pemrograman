/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package circle;

/**
 *
 * @author LENOVO
 */
public class Circle {
    private double radius;
    private String color;

    // default constructor
    public Circle() {
        radius = 1.0;
        color = "red";
    }

    // constructor radius
    public Circle(double r) {
        radius = r;
        color = "red";
    }

    // constructor radius + color (tambahan dari instruksi)
    public Circle(double r, String c) {
        radius = r;
        color = c;
    }

    public double getRadius() {
        return radius;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String c) {
        color = c;
    }

    public double getArea() {
        return radius * radius * Math.PI;
    }

    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}