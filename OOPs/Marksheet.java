
// // // //WAP to creat a class Student,input student name and marks of 3 subjects and generate the marksheet
// // // //of student with total,percentage and division of student.
// // // //(Impelement this program for 3students)


// // // import java.util.Scanner;

// // // class Student
// // // {
// // //     String sname;
// // //     int m1,m2,m3,total;
// // //     float per;
// // //     void input()
// // //     {
// // //         Scanner scan=new Scanner(System.in);
// // //         System.out.println("Enter Student Name,marks of 3 Subject");
// // //         sname=scan.next();
// // //         m1=scan.nextInt();
// // //         m2=scan.nextInt();
// // //         m3=scan.nextInt();
// // //     }
// // //     void result()
// // //     {
// // //         System.out.println("________________________________");
// // //         total=m1+m2+m3;
// // //         per=total/3.0f;
// // //         System.out.println("Student Name\t"+sname);
// // //         System.out.println("Total marks\t"+total);
// // //         System.out.println("Percentage\t"+per);
// // //         if(per>=60)
// // //         System.out.println("First Division");
// // //         else if(per>=45)
// // //         System.out.println("Second Division");
// // //         else if (per>=33)
// // //         System.out.println("Third Division");
// // //         else
// // //         System.out.println("Fail with Belt");
// // //     }
// // // }


// // // public class Marksheet {

// // //     public static void main(String[] args) {

// // //         Student stu1=new Student();
// // //         Student stu2=new Student();
// // //         Student stu3=new Student();
// // //         stu1.input();
// // //         stu2.input();
// // //         stu3.input();
// // //         stu1.result();
// // //         stu2.result();
// // //         stu3.result(); 
// // //     }
    
// // // }



// // import java.util.Scanner;
// // class Student{
// //     String sname;
// //     int m1,m2,m3,total;
// //     float per;

// //     void input()
// //     {
// //         Scanner scan=new Scanner(System.in);
// //         System.out.println("Enter the Student Name");
// //         sname=scan.next();
// //         m1=scan.nextInt();
// //         m2=scan.nextInt();
// //         m3=scan.nextInt();
// //     }
// //     void result()
// //     {
// //         System.out.println("_______________________");
// //         total=m1+m2+m3;
// //         per=total/3.0f;
// //         System.out.println("Student Name\t"+sname);
// //         System.out.println("Total marks\t"+total);
// //         System.out.println("Percentage\t"+per);
// //         if(per>=60)
// //         System.out.println("First Division");
// //         else if(per>=45)
// //         System.out.println("Second Division");
// //         else if(per>=33)
// //         System.out.println("Third Division");
// //         else
// //         System.out.println("Fail");

// //     }
// // }

// // public class Marksheet{
// //     public static void main(String[] args) {
// //         Student stu1=new Student();
// //         Student stu2=new Student();
// //         Student stu3=new Student();
// //         stu1.input();
// //         stu2.input();
// //         stu3.input();
// //         stu1.result();
// //         stu2.result();
// //         stu3.result();
// //     }
// // }



// import java.util.Scanner;

// class Student{
//     String sname;
//     int m1,m2,m3,total;
//     float per;

//     void input()
//     {
//         Scanner scan=new Scanner(System.in);
//         System.out.println("Enter the Student Name");
//         sname=scan.next();
//         m1=scan.nextInt();
//         m2=scan.nextInt();
//         m3=scan.nextInt();
//     }
//     void result()
//     {
//         System.out.println("____________________________");
//         total=scan.nextInt();
//         total=m1+m2+m3;
//         per=total/3.0f;
//         System.out.println("Studnet Name\t"+sname);
//         System.out.println("Total Marks\t"+total);
//         System.out.println("Percentage\t"+per);
//         if(per>=60)
//         System.out.println("First Division");
//         else if(per>=45)
//         System.out.println("Second Division");
//         else if(per>=33)
//         System.out.println("Third Division");
//         else
//         System.out.println("Fail");
//     }
// }

// public class Marksheet{
//     public static void main(String[] args) {
//         Student stu1=new Student();
//         Student stu2=new Student();
//         Student stu3=new Student();
//         stu1.input();
//         stu2.input();
//         stu3.input();
//         stu1.result();
//         stu2.result();
//         stu3.result();
//     }
// }


import java.util.Scanner;
class Student{
    String sname;
    int m1,m2,m3,total;
    float per;

    void input()
    {
        Scanner scan=new Scanner(System.in);
        System.out.println("Enter the SWtudent name");
        sname=scan.next();
        m1=scan.nextInt();
        m2=scan.nextInt();
        m3=scan.nextInt();
    }

    void result()
    {
        System.out.println("_________________");
        total=m1+m2+m3;
        per=total/3.0f;
        System.out.println("Student Name\t"+sname);
        System.out.println("Total Marks\t"+total);
        System.out.println("Percentage\t"+per);
        if(per>=60)
        System.out.println("First Division");
        else if(per>=45)
        System.out.println("Second Division");
        else if(per>=33)
        System.out.println("Third Division");
        else
        System.out.println("Fail");
    }
}

public class Marksheet
{
    public static void main(String[] args) {
        Student stu1=new Student();
        Student stu2=new Student();
        Student stu3=new Student();
        stu1.input();
        stu2.input();
        stu3.input();
        stu1.result();
        stu2.result();
        stu3.result();
    }
}