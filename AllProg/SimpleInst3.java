package AllProg;
//WAP to input values of p,r,t and compute value of compound

import java.util.Scanner;
class SimpleInst3 
{
    public static void main(String[] args) 
    {
        int p,r,t;
        double ta;
        double ci;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter p");
        p=scan.nextInt();
        System.out.println("Enter r");
        r=scan.nextInt();
        System.out.println("Enter t");
        t=scan.nextInt();
        ta=p*Math.pow((1+r/100.0),t);
        ci=ta-p;
        System.out.println("Simple Interest="+ci);

        switch(ch)
        {
            case 1:
            System.out.println("");
        }
        
    }
    
}
