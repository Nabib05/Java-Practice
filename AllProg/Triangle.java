package AllProg;
import java.util.*;
public class Triangle 
{

    public static void main(String[] args) 
    {
      int a,b,c;
      double s,ar;
      Scanner scan=new Scanner(System.in);
      System.out.println("Enter 3 sides of Tiangle(a,b,c)");
      a=scan.nextInt();
      b=scan.nextInt();
      c=scan.nextInt();
      s=(a+b+c)/2;
      ar=Math.sqrt(s*(s-a)*(s-b)*(s-c));
      System.out.println("Area of Triangle"+ar);

        
    }
    
}
