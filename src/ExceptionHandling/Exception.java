package ExceptionHandling;

class Exception
{
    static void method1(int a)
    {
        try
        {
            int b = 200 / a;
            int[] c = {1, 7, 19, 2};
            c[20] = 49;
        }

        catch (ArithmeticException e)
        {
            System.out.println("Division by zero");
            System.out.println("ArithmeticException occurred: " + e);
            System.out.println("Error message: " + e.getMessage());
        }

        catch (ArrayIndexOutOfBoundsException e)
        {
            System.out.println("Array index is out of bounds");
            System.out.println("ArrayIndexOutOfBoundsException occurred: " + e);
            System.out.println("Error message: " + e.getMessage());
        }
        System.out.println("After try/catch block.");
    }

    public static void main(String[] args)
    {
        method1(0);
        System.out.println();
        method1(5);
    }
}
