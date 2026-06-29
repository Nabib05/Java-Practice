// // //package OOPs;

// // import java.util.Scanner;

// // class Table {
// //    int i,n,t;
// //    void getdata()
// //    {
// //     Scanner scan=new Scanner(System.in);
// //     System.out.println("Enter the Number");
// //     n=scan.nextInt();
// //    } 
// //    void putdata()
// //    {
// //     for(i=1;i<=10;i++)
// //     {
// //         t=n*i;
// //         System.out.println(t);
// //     }
// //    }
// // }

// // public class RunTable
// // {
// //     public static void main(String[] args) {
// //         Table tab=new Table();
// //         tab.getdata();
// //         tab.putdata();
// //     }
// // }


// import java.util.Scanner;
// class Table{
    
//     int i,n,t;
//     void getdata()
//     {
//         Scanner scan=new Scanner(System.in);
//         System.out.println("Enter the Number");
//         n=scan.nextInt();
//     }
//     void putdata()
//     {
//         for(i=1;i<=10;i++)
//         {
//             t=n*i;
//             System.out.println(t);
//         }
//     }
// }

// public class RunTable{
//     public static void main(String[] args) {
//         Table obj=new Table();
//         obj.getdata();
//         obj.putdata();
//     }
// }


import java.util.Scanner;

import AllProg.Table;
class Table{
    int i,n,t;

    void getdata()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the Name");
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

public class RunTable
{
    public static void main(String[] args) {
        Table obj=new Table();
        obj.getdata();
        obj.putdata();
    }
}