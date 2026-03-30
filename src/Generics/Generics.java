package Generics;
class Box<T>
{
    private T value;

    public Box(T value)
    {
        this.value = value;
    }

    public T getValue()
    {
        return value;
    }

    public void setValue(T value)
    {
        this.value = value;
    }

    public String toString()
    {
        return "Box contains :" + value;
    }
    public void printTwice(T item)
    {
        System.out.println(item + " " + item);
    }

}

public class Generics
{
    public static void main(String[] args)
    {
        Box <Integer> b1 = new Box<>(10);
        Box <String> b2 = new Box<>("Hello");
        System.out.println(b1.getValue());
        System.out.println(b2.getValue());
        b1.setValue(20);
        b2.setValue("World");

        System.out.println("Updated b1: "+b1);
        System.out.println("Updated b2: "+b2);
        b1.printTwice(5);
        b2.printTwice("Java");

    }
}
