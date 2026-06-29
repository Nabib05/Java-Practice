


//WAP to input a no and check whether it is perfect on not.


import java.util.Scanner;
class Factor7perfect {
    public static void main(String[] args) {
        
        int n,i,sum=0;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("Factors are");
        for(i=1;i<=n;i++)
        {
            if(n%i==0)
            {
                sum=sum+i;
            }
        }
        if(n==sum)
        System.out.println("Perfect Number");
        else
        System.out.println("Not Perfect Number");
        
    }
    
}
