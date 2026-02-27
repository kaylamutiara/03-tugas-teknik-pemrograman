/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class Circle extends Shape {
    private double radius;
    
    // No-arg constructor
    public Circle() {
        super();  // panggil constructor Shape default
        radius = 1.0;
    }
    
    // Constructor dengan radius
    public Circle(double r) {
        super(); // warna tetap default (green, filled true)
        radius = r;
    }
    
    //Constructor lengkap
    public Circle(double r, String color, boolean filled) {
        super(color, filled); // panggil constructor Shape berparameter
        radius = r;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double r) {
        radius = r;
    }
    
    public double getArea() {
         return Math.PI * radius * radius;
    }
    
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
    
    @Override
    public String toString() {
        return "A Circle with radius = " + radius +
                ", which is a subclass of " + super.toString();
    }
}
