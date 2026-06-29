



class Base
{
    int a=10;
    void display()
    {
        System.out.println("This is Base class Method");
        System.out.println("a="+a);
    }
}
class Derived extends Base
{
    int b=20;
    void display()//Override
    {
        System.out.println("This is Derived class Method");
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
}

public class Overriding1 {
    public static void main(String[] args) {
        
        Derived D=new Derived();
        D.display();
    }
    
}
