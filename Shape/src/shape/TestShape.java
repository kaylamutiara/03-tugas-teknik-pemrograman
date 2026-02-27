/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class TestShape {
    public static void main(String[] args) {
        // Menguji constructor default
        Shape s1 = new Shape();
        System.out.println("Shape 1:");
        System.out.println(s1.toString());
        System.out.println("Color: " + s1.getColor());
        System.out.println("Filled: " + s1.isFilled());
        
        System.out.println();
        
        // Menguji constructor dengan parameter
        Shape s2 = new Shape("blue", false);
        System.out.println("Shape 2:");
        System.out.println(s2.toString());
        System.out.println("Color: " + s2.getColor());
        System.out.println("Filled: " + s2.isFilled());
    }   
}
