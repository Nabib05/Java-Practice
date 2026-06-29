package AllProg;
import java.util.Scanner;

class Sum9 {

    public static void main(String[] args) {
        
        int n,d,sum=0;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();//564
        while(n>0)
        {
            d=n%10;
            sum=sum+d;
            n=n/10;
        }
        System.out.println("Sum of Digit"+n);

    }
    
}
