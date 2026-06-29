


class Largest2
{
        int a,b,c;

    void get(int x,int y,int z)
    {
        a=x;
        b=y;
        c=z;
    }
    int large()
    {
        if(a<b && a<c)
        return a;
        else if(a<b)
        return b;
        else
        return c;
    }
}



public class LargestNum {

    public static void main(String[] args) {
        Largest2 L=new Largest2();
        L.get(5,4, 7);
        System.out.println("Largest Number="+L.large());  
    }
    
}
