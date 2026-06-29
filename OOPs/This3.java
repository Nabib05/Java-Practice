


class Number4{
    int a,b;

    Number4()
    {
        this(70);
        System.out.println("This is Constructor1");
    }
    Number4(int x)
    {
        this(x,80);
        System.out.println("This is Constructor2");
    }
    Number4(int x,int y)
    {
        a=x;
        b=y;
        System.out.println("Thisi constructor3");
    }
    void showdata()
    {
        System.out.println("a="+a);
        System.out.println("b="+b);
    }
}




public class This3 {
    public static void main(String[] args) {
        Number4 N1=new Number4();
        N1.showdata();
    }
    
}
