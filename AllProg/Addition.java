package AllProg;
import java.io.*;
public class Addition {
    public static void main(String[] args)throws IOException {
    int a,b,c;   
DataInputStream dis=new DataInputStream(System.in);
System.out.println("Enter 2 number");
a=Integer.parseInt(dis.readLine());
b=Integer.parseInt(dis.readLine());
c=a+b;
System.out.println("addition="+c);

    }
    
}
