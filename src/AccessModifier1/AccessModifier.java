package AccessModifier1;
public class AccessModifier
{
    public static int a = 10;
    private static int b = 20;
    protected static int c = 30;
    static int d = 40;
    public static void show()
    {
        System.out.println("Public a = "+a);
        System.out.println("Private b = "+b);
        System.out.println("Protected c = "+c);
        System.out.println("Default d = "+d);
    }
}
//Subclass in Same Package
class Subclass extends AccessModifier
{
    public static void main(String[] args)
    {
        Subclass obj = new Subclass();
        System.out.println("Public a = "+obj.a);
//      System.out.println("Private b = "+obj.b);
        System.out.println("Protected c = "+obj.c);
        System.out.println("Default d = "+obj.d);
    }
}
//Non Subclass Same Package
class SamePackage
{
    public static void main(String[] args)
    {
        AccessModifier obj = new AccessModifier();
        System.out.println("Public a = "+obj.a);
        //System.out.println("Private b = "+obj.b);
        System.out.println("Protected c = "+obj.c);
        System.out.println("Default d = "+obj.d);
    }
}
