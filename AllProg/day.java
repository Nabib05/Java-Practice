package AllProg;
//WAP to input day number and print the name of day using switch case


import java.util.Scanner;
class day {
    public static void main(String[]args)
    {
        int a,ch,res;

        Scanner scan=new Scanner(System.in);
        System.out.println("Enter a Number");
        a=scan.nextInt();
        System.out.println("1.Sunday\n 2.Monday\n 3.Tuesday\n 4.Wednesday\n 5.Thursday\n 6.Friday\n 7.Saturday\n");
        System.out.println("Enter the choice(1 to 7):");
        ch=scan.nextInt();
        switch(ch)
        {

            case 1:
            {
                res=1;
                System.out.println("Sunday="+res);
                break;
            }

             case 2:
            {
                res=2;
                System.out.println("Monday="+res);
                break;
            }
            case 3:
            {
                res=3;
                System.out.println("Tuesday="+res);
                break;
            }
            case 4:
            {
                res=4;
                System.out.println("Wednesday="+res);
                break;
            }
            case 5:
            {
                res=5;
                System.out.println("Thursday="+res);
                break;
            }
            case 6:
            {
                res=6;
                System.out.println("Friday="+res);
                break;
            }
            case 7:
            {
                res=7;
                System.out.println("Saturday="+res);
                break;
            }
            default:
            {
            System.out.println("Wrong choice,Try again");
            }

        }

    }
    
}
