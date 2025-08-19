/* 	Write a program that computes the area of a rectangle using a static Method called areaRectangle() 
*with a double return type. The method Accepts the Length and Width of the rectangle as parameters, 
calculates The area, and returns the result. (Area=Length×Width)*/

public class Qn6 {
        public static double areaRectangle(double length, double width) {
            return length * width;
        }
    
        public static void main(Stringa[] args) {
            double r = areaRectangle(4.0,7.0);
            System.out.println("area :" + r );
        }
    }