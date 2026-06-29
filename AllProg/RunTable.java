package AllProg;


import java.util.Scanner;

class Table
{
    int i,n,t;
    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Number of Table");
        n=scan.nextInt();
    }
    void putdata()
    {
        for(i=1;i<=10;i++)
        {
            t=n*i;
            System.out.println(t);
        }

    }
}


public class RunTable {
 
    public static void main(String[] args) {
        Table nn=new Table();
        nn.getdata();
        nn.putdata();
        
    }
}
