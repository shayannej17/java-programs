import java.util.*;
public class basic6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int x = n;
        int c =0;
        while(n>0){
            int a  = n%10;
            c++;
            n=n/10;
        }
        System.out.println("The number of digits of " + x + " is "+ c);
        

    }
    
}
