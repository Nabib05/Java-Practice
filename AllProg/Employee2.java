package AllProg;
import java.util.*;

class Employee2{
    public static void main(String[] args) 
    {
       String name;
       int code;
       float salary;
       Scanner scan=new Scanner(System.in);
       System.out.println("Enter employee name,code,salar");
       name=scan.nextLine();
       code=scan.nextInt();
       salary=scan.nextFloat();
       System.err.println("Enter name is"+name);
       System.err.println("Enter name is"+code);
       System.err.println("Enter name is"+salary);


    }

}