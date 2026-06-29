

class Company
{

    Company() 
    {
        System.out.println("Default constructor of class Company");
    }  
}

class Employee extends Company
{

    Employee() 
    {
        System.out.println("Default Constructor of classEmployee");
    }
    Employee(int x)
    {
        System.out.println("Perametrized Constructor of class Employee");
    }
    
}

public class ConsructorInheri {
    public static void main(String[] args) {
        Employee E1=new Employee();
        Employee E2=new Employee(5);

    }
    
}
