
//WAP to input values a,d,n of AP Series using Constructor and generate APSeries.
//( a  a+d a+2d a+3d,,,...a+(n-1)d)


import java.util.Scanner;

class AP{

    int a,d,n,i,t;

    AP()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Value of a,d,n");
        a=scan.nextInt();
        d=scan.nextInt();
        n=scan.nextInt();
    }
    void printAP()
    {
        System.out.println("-----------APSeries---------");
        for(i=0;i<n;i++)
        {
            t=a+i*d;
            System.out.println(t);
        }
    }
}


public class APSeries {
    public static void main(String[] args) {
        AP ob=new AP();
        ob.printAP();
    }    
}
