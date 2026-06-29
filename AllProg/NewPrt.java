package AllProg;

import java.util.Scanner;
class Prt
{
    double p,r,t,ta,si,ci;
    void getData()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Princple,rate,time");
        p=scan.nextDouble();
        r=scan.nextDouble();
        t=scan.nextDouble();
    }
    void findsi()
    {
        si=p*r*t/100;
        System.out.println("Simple Interest"+si);
    }
    void findci()
    {
        ta=p*Math.pow((1+r/100),t);
        ci=ta-p;
        System.out.println("Compound Interest"+ci);
    }

}

public class NewPrt {
    public static void main(String[] args) {
        Prt pr=new Prt();
        pr.getData();
        pr.findsi();
        pr.findci();
    }
    
}
