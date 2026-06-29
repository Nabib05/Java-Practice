package AllProg;



import java.util.Scanner;
class Simplecase 
{
    public static void main(String[] args) 
    {
        double p,r,t,si,ci,ta;
        int ch;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Principle,Rate,Time");
        p=scan.nextDouble();
        r=scan.nextDouble();
        t=scan.nextDouble();
        System.out.println("1.Simple Interest 2.Compound Interest");
        System.out.println("Enter the choice(1 to 2)");
        ch=scan.nextInt();
        switch(ch)
        {
            case 1:
            {
                si=p*r*t/100;
                System.out.println("Simple Interest="+si);
                break;
            }

            case 2:
            {
                ta=p*Math.pow((1+r/100),t);
                ci=ta-p;
                System.out.println("Compound Interest="+ci);
                break;
            }

            default:
            {
                System.out.println("Wron choice");
            }
        }
        
        
    }
    
}
