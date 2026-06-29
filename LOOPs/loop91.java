package LOOPs;
public class loop91 {
    public static void main(String[] args) {
        
        int i,sum=0,term;
        i=term=2;
        while(i<=20)
        {
            term=i*i+1;
            System.out.println(term+"+");
            sum=sum+term;
            i++;
        }
        System.out.println("\b"+sum);
    }
    
}
