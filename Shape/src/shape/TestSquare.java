/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package shape;

/**
 *
 * @author LENOVO
 */
public class TestSquare {
    public static void main(String[] args) {

        // Test constructor default
        Square s1 = new Square();
        System.out.println("Square 1:");
        System.out.println(s1);
        System.out.println("Side: " + s1.getSide());
        System.out.println("Area: " + s1.getArea());
        System.out.println("Perimeter: " + s1.getPerimeter());
        System.out.println();

        // Test constructor dengan side
        Square s2 = new Square(4.0);
        System.out.println("Square 2:");
        System.out.println(s2);
        System.out.println("Side: " + s2.getSide());
        System.out.println("Area: " + s2.getArea());
        System.out.println("Perimeter: " + s2.getPerimeter());
        System.out.println();

        // Test constructor lengkap
        Square s3 = new Square(5.0, "blue", true);
        System.out.println("Square 3:");
        System.out.println(s3);
        System.out.println("Side: " + s3.getSide());
        System.out.println("Area: " + s3.getArea());
        System.out.println("Perimeter: " + s3.getPerimeter());
        System.out.println();

        // Test setWidth (harus mengubah length juga)
        s3.setWidth(7.0);
        System.out.println("After setWidth(7.0):");
        System.out.println("Side: " + s3.getSide());
        System.out.println("Area: " + s3.getArea());
        System.out.println("Perimeter: " + s3.getPerimeter());

    }
}