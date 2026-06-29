

// WAP to creat a class Interest, now input values of principle,rate,time using default 
//Constructor and compute Simple and compound Interest using methods


import java.util.Scanner;

class Inste{

    int p,r,t;
    double si,ci,ta;
    
    Inste()  // Explicit default Constructor
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Principle,Rate,Time");
        p=scan.nextInt();
        r=scan.nextInt();
        t=scan.nextInt();
    }

    void si()
    {
        si=p*r*t/100;
        System.out.println("Simple Interest="+si);
    }

    void ci()
    {
        ta=p*Math.pow((1+r/100),t);
        ci=ta-p;
        System.out.println("Compound Interest="+ci);
    }
}


public class PrincpleInste {
    public static void main(String[] args) {
        Inste obj=new Inste();
        obj.si();
        obj.ci();
    }
    
}
