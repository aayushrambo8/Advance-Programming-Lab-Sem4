package Constructor;
        
class A
{
    int i,j;
    A(int i, int j)
    {
        this.i = i;
        this.j = j;
    }
    void showing()
    {
        System.out.printf("i = %d and j = %d\n",i,j);
    }
}
class B extends A
{
    int k;
    B(int a, int b, int c)
    {
        super(a,b);
        k = c;
    }
    void show()
    {
        System.out.println("k = "+k);
    }
}
class Test
{
    public static void main(String[] args)
    {
        A objA = new A(2,1);
        objA.showing();
        B objb = new B(5,10,15);
        objb.showing(); 
        objb.show();
    }
}