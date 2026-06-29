package AllProg;


import java.util.Scanner;
public class Table {

    public static void main(String[] args) {
        
        int n,i,t;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number");
        n=scan.nextInt();
        System.out.println("______output_____");
        i=1;
        do
        {
            t=n*i;
            System.out.println(t);
            i++;
        }while(i<=10);

    }
    
}
