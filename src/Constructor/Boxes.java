package Constructor;

import java.util.Scanner;
public class Boxes
{
    double length, height, breadth;

    void setDimension(double l, double b, double h)
    {
        length = l;
        breadth = b;
        height = h;
    }
    
    double volume()
    {
        return length * breadth * height;
    }

    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        Boxes box1 = new Boxes();
        Boxes box2 = new Boxes();
        Boxes box3 = new Boxes();
        System.out.println("Enter dimensions of Box 1:");
        box1.setDimension(obj.nextDouble(), obj.nextDouble(), obj.nextDouble());
        System.out.println("Enter dimensions of Box 2:");
        box2.setDimension(obj.nextDouble(), obj.nextDouble(), obj.nextDouble());
        System.out.println("Enter dimensions of Box 3:");
        box3.setDimension(obj.nextDouble(), obj.nextDouble(), obj.nextDouble());
        System.out.printf("Volume of Box 1 = %.2f\n", box1.volume());
        System.out.printf("Volume of Box 2 = %.2f\n", box2.volume());
        System.out.printf("Volume of Box 3 = %.2f\n", box3.volume());
    }
}
