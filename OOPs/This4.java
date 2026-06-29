


class Display
{
    void msg()
    {
        System.out.println("This is method msg()");
    }
   void show()
    {
        System.out.println("This is method show");
    }
    void showdata()
    {
        System.out.println("This is class Display");
        this.msg();
        show();
    }
}


public class This4 {
    public static void main(String[] args) {
        Display ob=new Display();
        ob.msg();
        ob.show();
        ob.showdata();
    }
    
}
