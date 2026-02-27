/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class Rectangle extends Shape {
    double width;
    double length;
    
    public Rectangle() {
        super();
        width = 1.0;
        length = 1.0;
    }
    
    public Rectangle(double w, double l) {
        super();
        width = w;
        length = l;
    }
    
    public Rectangle(double w, double l, String color, boolean filled) {
        super(color, filled);
        width = w;
        length = l;
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double w) {
        width = w;
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double l) {
        length = l;
    }
    
    public double getArea() {
        return width * length;
    }
    
    public double getPerimeter() {
        return 2 * (width + length);
    }
    
    @Override
    public String toString() {
        return "A Rectangle with width = " + width +
                " and length = " + length + ", which is a subclass of " + super.toString();
    }
}

