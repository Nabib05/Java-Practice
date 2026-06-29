


class Interest
{
    int p,r,t;

    void getdada(int x,int y,int z)
    {
        p=x;
        r=y;
        t=z;

    }
}

class Simple extends Interest
{
    int si;
    void findsi()
    {
        si=p*r*t/100;
        System.out.println("Simple Interest="+si);
    }

}

class Compound extends Interest
{
    double ci,ta;
    void findci()
    {
        ta=p*Math.pow((1+r/100.0),t);
        ci=ta-p;
        System.out.println("Compound Interest="+ci);
    }
}



public class PRT {
    public static void main(String[] args) {
        Simple S=new Simple();
        Compound C=new Compound();
        S.getdada(10000, 5, 2);
        C.getdada(1000, 4, 2);
        S.findsi();
        C.findci();

    }
    
}
