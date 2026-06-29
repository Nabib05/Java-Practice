



abstract class Series
{
    int a,d,n;

    Series() 
    {
        a=3;
        d=2;
        n=7;
    }
    abstract void printSeries();
}
class APSeries extends Series
{
    int t,i;
    void printSeries()
    {
        System.out.println("APSeries");
        for(i=0;i<n;i++)
        {
            t=a+i*d;
            System.out.println(t);
        }
    }
}

class GPSeries extends Series
{
    int T,i;
    void printSeries()
    {
        System.out.println("GPSeries");
        for(i=0;i<n;i++)
        {
            T=(int)(Math.pow(d,i));
            System.out.println(T);
        }
    }
}

public class TestAbstract2 {
    public static void main(String[] args) {
        APSeries AP=new APSeries();
        GPSeries GP=new GPSeries();
        AP.printSeries();
        GP.printSeries();
    }
    
}
