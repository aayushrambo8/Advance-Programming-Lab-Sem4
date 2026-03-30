package Thread;

class T implements Runnable
{
    Thread t;

    T(String name)
    {
        t = new Thread(this, name);
        System.out.println("CT = " + t);
        t.start();
    }

    public void run()
    {
        try
        {
            for (int i = 0; i < 5; i++)
            {
                System.out.println("CT = " + i);
                Thread.sleep(500);
            }
        }
        catch (InterruptedException e)
        {
            System.out.println("Child thread interrupted");
        }
    }

    public static void main(String[] args)
    {
        T thd = new T("Child Thread");

        try
        {
            for (int i = 100; i < 105; i++)
            {
                System.out.println("MT = " + i);
                Thread.sleep(1000);
            }
        } catch (InterruptedException e)
        {
            System.out.println("Main thread interrupted");
        }
    }
}