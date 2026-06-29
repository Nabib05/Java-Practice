package LOOPs;
public class loop84 {
    public static void main(String[] args) {
        
        int i,sum=0,term;
        i=11;
        
        while(i<=50)
        {
            term=i;
            sum=sum+i;
            System.out.println(term+"+");
            i++;
        }
        System.out.println("\b"+sum);
    }
    
}
