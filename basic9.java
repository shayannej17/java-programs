import java.util.*;
public class basic9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a  six digit number with numbers 1,2,3,4,5,6,");
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=6;i++){
            int a = n%10;
            sum +=i*(int)Math.pow(10,a-1);
            n = n/10;

        }
        
        
        System.out.println(sum);
    }
}