package Abstraction;

public class Fig
{
    double d1,d2;

    Fig(double d1, double d2)
    {
        this.d1=d1;
        this.d2=d2;
    }
    void area()
    {
        System.out.println("Area of the figure can be calculated here");
    }
}

class Rect extends Fig
{
    Rect(double a, double b)
    {
        super(a,b);
    }

    void area()
        {
        System.out.println("Area of rectangle = "+ d1*d2);
        }
}

class Triangle extends Fig
{
    Triangle(double a, double b)
    {
        super(a, b);
    }

    void area()
    {
        System.out.println("Area of the triangle = "+ d1*d2/2);
    }
}
