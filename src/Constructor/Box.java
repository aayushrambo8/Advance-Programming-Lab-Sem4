package Constructor;

import java.util.*;
public class Box
{
    double length, breadth, height,side;
    Box(double l, double b, double h)
    {
        this.length = l;
        this.breadth = b;
        this.height = h;
    }
    public Box(double len)
    {
        this.side = len; 
    }
    double volumeCuboid()
    {
        return length*breadth*height;
    }
    double volumeCube()
    {
        return Math.pow(side,3);
    }

    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter Dimensions of the Cuboid: ");
        Box cuboid = new Box(obj.nextDouble(), obj.nextDouble(), obj.nextDouble());
        System.out.println(cuboid.volumeCuboid());
        System.out.println("Enter Dimensions of the Cube: ");
        Box cube = new Box(obj.nextDouble());
        System.out.println(cube.volumeCube());
    }
}