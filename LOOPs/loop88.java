package LOOPs;


public class loop88 {
    public static void main(String[] args) {
        
        int i,sum=0,term;
        i=term=1;
        while(i<=25)
        {
            term=i*i;
            System.out.println(term+"+");
            
            sum=sum+term;
            i++;
        }
        System.out.println("\b"+sum);
    }
    
}
