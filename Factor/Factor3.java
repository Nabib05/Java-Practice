

//WAP to find and print of even factor.


import java.util.Scanner;
public class Factor3 {

    public static void main(String[] args) {

        int n,i;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        for(i=1;i<=n;i++)
        {
            if(n%i==0 && i%2==0)
            {
                System.out.println(i);
            }
        }


    }
    
}
