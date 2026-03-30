package Abstraction;

abstract class Shape
{
    abstract double area();
    abstract double volume();
}

class Rectangle extends Shape
{
    double length, breath;
    Rectangle(double l, double b)
    {
        length = l;
        breath = b;
    }
    double area()
    {
        return length * breath;
    }
    double volume()
    {
        return 0;
    }
}

class Box extends Shape
{
    double length, breadth, height;
    Box(double l, double b, double h)
    {
        length = l;
        breadth = b;
        height = h;
    }
    double area()
    {
        return 2 * (length * breadth + breadth * height + height * length);
    }
    double volume()
    {
        return length*breadth*height;
    }
}
public class Test
{
    public static void main(String[] args)
    {
        Shape r = new Rectangle(4,5);
        System.out.println("Area of rectangle = " + r.area());
        Shape b = new Box(3,4,5);
        System.out.println("Surface Area of Box = " + b.area());
        System.out.println("Volume of Box = " + b.volume());
    }
}