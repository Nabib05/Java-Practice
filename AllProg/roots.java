package AllProg;
import java.util.Scanner;
public class roots 
{
    public static void main(String[] args) 
    {
      int a,b,c;
      double d,r1,r2;
      
      Scanner scan=new Scanner(System.in);
      System.out.println("Enter the Value of a,b,c");
      a=scan.nextInt();
      b=scan.nextInt();
      c=scan.nextInt();
      d=b*b-4*a*c;
      if(d>0)
      {
        r1=(-b+Math.sqrt(d))/(2*a);
        r2=(-b-Math.sqrt(d))/(2*a);
        System.out.println("Root1="+r1);
        System.out.println("Root2="+r2);
      }
      else if(d==0)
      {
        r1=-b/(2*a);
        System.out.println("Both roots are"+r1);
      }
      else 
      {
      System.out.println("No real Roots");
      }
    }
    
}
