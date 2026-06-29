
//Wap to creat a class interest,Now input values of principle,rate,Time and compute Simple,Compound Interest using class and object



import java.util.Scanner;

class Run{

    double p,r,t,si,ci,ta;

    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Principle,Rate,Time");
        p=scan.nextDouble();
        r=scan.nextDouble();
        t=scan.nextDouble();
    }

    void findsi()
    {
        si=p*r*t/100;
        System.out.println("Simple Interest="+si);
    }

    void findci()
    {
        ta=p*Math.pow((1+r/100),t);
        ci=ta-p;
        System.out.println("Compound Interest="+ci);
    }
}

public class RunInterest{
    public static void main(String[] args) {
        Run obj=new Run();
        obj.getdata();
        obj.findsi();
        obj.findci();
    }
}

