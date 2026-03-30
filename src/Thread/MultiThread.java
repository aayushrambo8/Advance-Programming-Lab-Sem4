package Thread;

class Tee implements Runnable
{
    Thread t;
    String name;

    Tee(String name)
    {
        this.name = name;
        t = new Thread(this, name);
        System.out.println("Thread created: " + t);
        t.start();
    }

    public void run()
    {
        for (int i = 1; i <= 10; i++)
        {
            System.out.println(name + " = " + i);
            try
            {
                Thread.sleep(1500);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
        }
        System.out.println(name + " finished");
    }
}

public class MultiThread
{
    public static void main(String[] args)
    {
        Tee ct1 = new Tee("Child Thread 1");
        Tee ct2 = new Tee("Child Thread 2");
        for (int i = 101; i <= 120; i++)
        {
            System.out.println("MT = " + i);
            try
            {
                Thread.sleep(1000);
            } catch (InterruptedException e)
            {
                throw new RuntimeException(e);
            }
            System.out.flush();
        }
        System.out.println("Main Thread finished");
    }
}
