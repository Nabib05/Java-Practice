



//WAP to compute Simple intrest with implementation of 
//1.Default Constructor
//2.Call By value Constructor
//3.call by reference






//WAP to compute Simple intrest with implementation of 
//1.Default Constructor
//2.Call By value Constructor
//3.call by reference


class Interest
{
    int p,r,t,si;

    Interest()
    {
        p=1000;
        r=5;
        t=2;
    }

    Interest(int x, int y,int z)
    {
        p=x;
        r=y;
        t=z;
    }

    Interest(Interest ist)
    {
        p=ist.p;
        r=ist.r;
        t=ist.t;
    }

    void findsi()
    {
        si=p*r*t/100;
        System.out.println("Simple Interest="+si);
    }
}


public class Interest2 {
public static void main(String[] args) {
    Interest s1=new Interest();
    Interest s2=new Interest();
    Interest s3=new Interest(s2);
    s1.findsi();
    s2.findsi();
    s3.findsi();
}

}

