

class Number3{

    int a,b;
    void getdata(int x,int y)
    {
        this.a=a;
        this.b=b;
    }
    
    void add()
    {
        System.out.println("value="+a);
        System.out.println("value="+b);
        int c=a+b;
        System.out.println("Addition="+c);
    }
}



public class This2 {
    public static void main(String[] args) {
        Number3 ob=new Number3();
        ob.getdata(5, 4);
        ob.add();
    }
    
}
