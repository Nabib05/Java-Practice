package LOOPs;
public class loop90 
{
    public static void main(String[] args) {
        
        int i,sum=0,term;
        i=1;
        while(i<=20)
        { 
            term=i*i-1;
            System.out.print(term+"+");
            sum=sum+term;
            i++;

        }
        System.out.println("\b"+sum);
    }
    
}
