/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package circle;
/**
 *
 * @author LENOVO
 */
public class TestCylinder {
    public static void main(String[] args) {
        // test method
        Cylinder c1 = new Cylinder();
        Cylinder c2 = new Cylinder(10.0);
        Cylinder c3 = new Cylinder(2.0, 10.0);

        System.out.println("Cylinder:"
            + " radius=" + c1.getRadius()
            + " height=" + c1.getHeight()
            + " area=" + c1.getArea()
            + " volume=" + c1.getVolume()
            + " color=" + c1.getColor());
        
        System.out.println("Cylinder:"
            + " radius=" + c2.getRadius()
            + " height=" + c2.getHeight()
            + " area=" + c2.getArea()
            + " volume=" + c2.getVolume()
            + " color=" + c2.getColor());
        
        System.out.println("Cylinder:"
            + " radius=" + c3.getRadius()
            + " height=" + c3.getHeight()
            + " area=" + c3.getArea()
            + " volume=" + c3.getVolume()
            + " color=" + c3.getColor());
               
// test toString
System.out.println(c1);
System.out.println(c2);
System.out.println(c3);
    }
}