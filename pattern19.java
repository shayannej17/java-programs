
import java.util.*;
public class pattern19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        for(int i =1; i<=n;i++){
            for(int j =1;j<=n;j++){
                if( (j==(n/2)+1) || (i==(n/2)+1) ||
                 (i==1 && j<(n/2)+1) || (i==n && j>(n/2)+1) ||
                  (j==1 && i>(n/2)+1) || (j==n && i<(n/2)+1) ){
                    System.out.print("* ");

                }
                else{
                    System.err.print("  ");
                }
            }
            System.out.println();

        
        }
    }
    
}
