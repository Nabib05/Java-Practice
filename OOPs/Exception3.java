import java.util.Scanner;

public class Exception3 {
    public static void main(String[] args) 
    {
        int ar[]=new int[10];
        int index,n;
        Scanner scan=new Scanner(System.in);
        try
        {
            System.out.println("Enter the Index and Element");
            index=scan.nextInt();
            n=scan.nextInt();
            ar[index]=n/index;
            System.out.println("Success............");
        }
        catch(ArithmeticException ae)
        {
            System.out.println("It can not be Deivide by 0");
        }
        catch(ArrayIndexOutOfBoundsException ae)
        {
            System.out.println("Invalid Index");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        System.out.println("End of Program");
        
    }
    
}
