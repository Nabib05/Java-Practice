

// //WAP to create a class book ,now input book name,page number,cost selling price and
// // print book name,page number with profit or less


// import java.util.Scanner;
// class book
// {
//         String name;
//         int page;
//         float cp,sp;


//         void getdata()
//         {
//             Scanner scan=new Scanner(System.in);
//             System.out.println("Enter Book Name and page number");
//             name=scan.next();
//             page=scan.nextInt();
//             System.out.println("Enter the cost and Selling price");
//             cp=scan.nextFloat();
//             sp=scan.nextFloat();
//         } 
//         void putdata()
//         {
//            System.out.println("_____________________________");
//            System.out.println("Book Name\t"+name);
//            System.out.println("Page Number\t"+page);
//            if(sp>cp)
//            System.out.println("Profit\t"+(sp-cp));
//            else if(cp>sp)
//            System.out.println("Loss\t"+(cp-sp));
//            else
//            System.out.println("No profit No loss"); 
//         }

// }


// public class RunBook {
//     public static void main(String[] args) {   
//         book b1=new book();
//         book b2=new book();
//         book b3=new book();
//         b1.getdata();
//         b2.getdata();
//         b3.getdata();
//         b1.putdata();
//         b2.putdata();
//         b3.putdata();
    
// }
// }

import java.util.Scanner;
class Book
{
    String bname;
    int page;
    float sp,cp;
    static int count=1;   //allocates memory once
    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter Book Name and Page Number");
        bname=scan.nextLine();
        page=scan.nextInt();
        System.out.println("Enter Cost and Selling Price");
        cp=scan.nextFloat();
        sp=scan.nextFloat();
    }
    void putdata()
    {
        System.out.println("___________________");
        System.out.println(Count+"Book Name\t"+bname);
        System.out.println("Page Number\t"+page);
        if(sp>cp)
        System.out.println("Profit\t"+(sp-cp));
        else if(cp>sp)
        System.out.println("Loss\t"+(cp-sp));
        else
        System.out.println("No Profit No Loss");
    }
}

public class RunBook{
    public static void main(String[] args) {
        Book b1=new Book();
        Book b2=new Book();
        Book b3=new Book();
        b1.getdata();
        b2.getdata();
        b3.getdata();
        b1.putdata();
        b2.putdata();
        b3.putdata();
    }
}