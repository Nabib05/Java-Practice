package AllProg;


import java.util.Scanner;
public class Factorial {
    public static void main(String[] args) {

        int n,i,f=1;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        i=1;
        do { 
            f=f*i;
            i++;
        } while (i<=n);
        System.out.println("Factorial="+f);
        
    }
    
}
