package Constructor;

class ParentClass
{
//    Level 1: Parent
    int i,j;
    ParentClass(int i, int j)
    {
        this.i = i;
        this.j = j;
    }
    void show()
    {
        System.out.println("i = "+i+" j = "+j);
    }
}
class Child1 extends ParentClass
{
//    Level 2: SubClass
    int k ;
    Child1(int a, int b, int c)
    {
        super(a,b);
        this.k = c;
    }
    void showK()
    {
        System.out.println("k = "+k);
    }
}
class Sum extends Child1
{
//    Level 3: SubClass 2
    int add;
    Sum(int a, int b, int c)
    {
        super(a,b,c);
        add = i+j+k;
    }
    void showAdd()
    {
        System.out.println("Sum = "+add);
    }
}
class Difference extends ParentClass
{
//    Level 2: hierarchy
    int sub;
    Difference(int x, int y)
    {
        super(x,y);
        sub = x-y;
    }
    void showSub()
    {
        System.out.println("Difference = "+sub);
    }
}
class Test
{
    public static void main(String[] args)
    {
        Sum obj1 = new Sum(10,20,30);
        Difference obj2 = new Difference(50,60);
        obj1.show();
        obj1.showK();
        obj1.showAdd();
        obj2.show();
        obj2.showSub();
    }
}