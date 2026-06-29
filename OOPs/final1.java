




class Number5
{
    int a=30,b=40;
    final int c=90;
}
class Value extends Number5
{
    int a=70,b=80;
    void showdata()
    {
        System.out.println("Sub class(Value)");
        System.out.println("a="+a);
        System.out.println("b="+b);
        System.out.println("Super class(Number)"); 
        System.out.println("a="+super.a);
        System.out.println("b="+super.b);
    }
} 



public class final1 {
    public static void main(String[] args) {
        Value ob=new Value();
        ob.showdata();
    }
    
}

