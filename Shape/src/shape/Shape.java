/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class Shape {
    private String color;
    private boolean filled;
    
    public Shape() {
        color = "green";
        filled = true;
    }
    
    public Shape(String c, boolean f) {
        color = c;
        filled = f;
    }
    
    public String getColor() {
        return color;
    }
        
    public boolean isFilled() {
        return filled;
    }
    
    @Override
    public String toString() {
        return "A Shape with color of " + color + " and "
                + (filled ? "filled" : "Not filed");
    }
}
