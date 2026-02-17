import java.util.*;
public class pattern8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for(int i =1;i<=n;i++){
            int space = n-i;
            for(int j =1; j<=space;j++){
                System.out.print(" ");
            }
            System.out.print("*");
            System.out.println();
        }
        
    }
    
}
