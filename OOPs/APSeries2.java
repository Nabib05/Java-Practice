

class APS2{
    int a,d,n;

    void putdata(int x,int y,int z)
    {
        a=x;
        d=y;
        n=z;
    }
}


class Series extends APS2
{
    int t,i;
        void printAP()
    {
        System.out.println("APSeries");
        for(i=0;i<n;i++)
        {
            t=a+i*d;  //AP series
            System.out.println(t);
        }
    }
}


class Series1 extends APS2
{
    int T,i;
    void printGP()
    {
        System.out.println("GPseries");
        for(i=0;i<n;i++)
        {
            T=(int)(a*Math.pow(d,i));
            System.out.println(T); //A,ad,ad^2,ad^3,....ad^(n-1)
        }
    }
}


public class APSeries2 {
    public static void main(String[] args) {
        Series S=new Series();
        Series1 P=new Series1();
        S.putdata(10, 5, 6);
        P.putdata(2, 3, 4);
        S.printAP();
        P.printGP();
    }
    
}
