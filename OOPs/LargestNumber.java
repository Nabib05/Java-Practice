


import java.util.*;

class Number {
    int a,b,c;

    void getdata(int x,int y,int z)
    {
        a=x;
        b=y;
        c=z;
    }
    int large()
    {
        if(a>b && a>c)
        return a;
        else if(a>b)
        return b;
        else
        return c;
    }
    
    
}

public class LargestNumber{
    public static void main(String[] args) {
        
        Number obj=new Number();
        obj.getdata(20,30,15);
        System.out.println("Largest Number="+obj.large());
    }

}
