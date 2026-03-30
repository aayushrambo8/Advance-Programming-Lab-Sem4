package Constructor;

import java.util.*;
class IfPrime
{
    public static void main(String[] args)
    {
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number to check if it is prime: ");
        int number = obj.nextInt();
        ifPrime(number);
    }
    static void ifPrime(int number)
    {
        int counter = 0;
        for(int i = 1; i<number;i++)
            if(number%i==0)
                counter++;
        if(counter>=2)
            System.out.printf("The number %d is not a prime number\n",number);
        else
            System.out.printf("The number %d is a prime number\n",number);
    }
}
