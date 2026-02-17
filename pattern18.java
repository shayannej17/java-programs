import java.util.*;
public class pattern18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        int t = (n/2)+1;
        int temp =n;
        for(int i =1;i<=t;i++){
            int space = i-1;
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=temp;j++){
                System.out.print("*");
            }
            System.out.println();
            temp-=2;

        }
        int m = (n/2);
        for(int i=1;i<=m;i++){
            int space=m-i;
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j = 1;j<=(2*i)+1;j++){
                System.out.print("*");
            }
            System.out.println();
        }

    }
    
}
