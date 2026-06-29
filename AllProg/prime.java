package AllProg;

//WAP to input a number and check that it is prime number



import java.util.Scanner;
public class prime {

    public static void main(String[] args) {
        
          int i,n,flag=0;

          Scanner scan=new Scanner(System.in);
          System.out.println("ENter the Number");
          n=scan.nextInt();
          i=2;
          do{
            if(n%i==0)
            {
                flag++;
                break;
            }
            i++;
          } while(i<n);
          {
            
          }



    }

  
}
