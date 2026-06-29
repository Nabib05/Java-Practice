package AllProg;


import java.util.Scanner;
class Book2 {
    public static void main(String[] args) 
    {
        String bname;
        int page;
        float cp,sp;
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Book Name");
        bname=scan.next();
        page=scan.nextInt();
        System.out.println("Enter Cost and Selling Price");
        cp=scan.nextFloat();
        sp=scan.nextFloat();
        System.out.println("Book Name\t"+bname);
        System.out.println("Page Number\t"+page);
        if(sp>cp)
        System.out.println("Profit\t"+(sp-cp));
        else if(cp>sp)
        System.out.println("Loss\t"+(cp-sp));
        else
        System.out.println("No profit No loss");  
    }
    
}