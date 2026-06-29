package AllProg;

//WAP to print n to 1 Even number series with sum of all elements



import java.util.Scanner;
public class EvenSeries 
{
    public static void main(String[] args) 
    {
        
        int n,i,sum=0;
        

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the number");
        n=scan.nextInt();
        System.out.println("_____output_____");
        i=n;
        do 
        { 
            if(i%2==0)
            {
                System.out.println(i);
                sum=sum+i;
            }
             i--;
           
        }while(i>=1);
        System.out.println("sum="+sum);

    }
}

