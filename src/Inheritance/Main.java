package Inheritance;

public class Main
{
    public static void main(String[] args)
    {
        Dog dog = new Dog();
        Cat cat = new Cat();
        System.out.println(dog.breaths());
        System.out.println(cat.breaths());
        System.out.println(cat.meows());
        System.out.println(dog.barks());
        GermanShepherd germanShepherd = new GermanShepherd();
        GoldenRetriever goldenRetriever = new GoldenRetriever();
        germanShepherd.coatColour();
        goldenRetriever.coatColour();
        
    }
}