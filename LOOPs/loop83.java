package LOOPs;
public class loop83 {
    public static void main(String[] args) {
        
        int i,term,sum=0;
        i=1;
        while(i<=20)
        {
            term=i;
            System.out.println(term+"+");
            sum=sum+term;
            i++;
        }
        System.out.println("\b"+sum);

    }
    
}
