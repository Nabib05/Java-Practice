package AllProg;
public class Frog {
    public static void main(String[] args) {
        
        int d=0,h=0;
        while(true)
        {
            h++;
            d=d+3;
            if(d>=30)
            break;//terminate outer control
            d=d-2;
        }
        System.out.println("Hours"+h);
    }
    
}
