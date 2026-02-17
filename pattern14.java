import java.util.*;
public class pattern14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for(int i=1;i<=10;i++){
            int t = n*i;
            System.out.print(n + "x" + i + "=" + t);
            System.out.println();
        }
        
    }
    
}
