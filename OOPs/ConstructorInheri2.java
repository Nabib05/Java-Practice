

class Company2
{

    Company2(int x) 
    {
        System.out.println("Parametrized Default Constructor of class Company");
    } 
}

class Employee extends Company2
{

    Employee() 
    {
        super(10 );
        System.out.println("Default Constructor of class Employee");
    }
    
}

public class ConstructorInheri2 {
    public static void main(String[] args) {

        Employee emp=new Employee();
    }
    
}
