package AccessModifier2;
import AccessModifier1.AccessModifier;
class Subclass extends AccessModifier
{
     public static void show()
    {
        System.out.println("Public a = "+a);
//        System.out.println("Private b = "+b);
//        System.out.println("Protected c = "+c);
//        System.out.println("Default d = "+d);
    }

    static void main(String[] args)
    {
        show();
    }
}