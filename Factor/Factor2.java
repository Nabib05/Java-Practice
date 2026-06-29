

//WAP to find sum of factors of a number.


import java.util.Scanner;
public class Factor2 {
    public static void main(String[] args) {

        int n,i,sum,odd=0;
        int even=0;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
       
        for(i=1;i<=n;i++)
        {
            
                if(i%2==0){
                    even=even+i;
                }
                else{
                   
                    odd=odd+i;
                }
            
           
        }
        System.out.println("sum of even: "+even);
        System.out.println("sum of odd: "+odd);
        sum=even+odd;
        System.out.println("Sum of odd even: "+sum);

        
    }
    
}
