package week_1;

import java.util.Scanner;

public class Q04_TriangleArea {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter side a: ");
        double a = sc.nextDouble();
        System.out.print("Enter side b: ");
        double b = sc.nextDouble();
        System.out.print("Enter side c: ");
        double c = sc.nextDouble();

        if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("These sides do not form a valid triangle.");
        } else {
            double s = (a + b + c) / 2;                       // semi-perimeter
            double area = Math.sqrt(s * (s - a) * (s - b) * (s - c)); // Heron's formula
            System.out.println("Area of the triangle = " + area);
        }
        sc.close();
    }
}
