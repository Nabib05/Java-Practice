package Factor;
import java.util.Scanner;

public class FactorOdd {
        public static void main(String[] args) {
        
        int i,n,sum=0;
        
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Factors are");
         for(i=1;i<=n;i++)
         {
            if(n%i==1);
            {
                sum=sum+1;
            System.out.println(i);
            }
            System.out.println("sum="+sum);

         }
    }
    
}