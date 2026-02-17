import java.util.*;
public class basic5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int a =0;
        int b =1;
        System.out.println("Enter the no. of terms");
        int n =sc.nextInt();
        System.out.println("0");
        System.out.println("1");
         
        for(int  i =1;i<=n-2;i++){
            int c =a+b;
            System.out.println(c);
            a=b;
            b=c;
        }

       
    }
    
}
