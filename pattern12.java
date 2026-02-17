import java.util.*;
public class pattern12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        System.out.println("0");
        System.out.println("1"+" "+"1");
        int a =1;
        int b=1;
        for(int i=1;i<=n-2;i++){
            for(int j =1;j<=i+2;j++){
                int c =a+b;
                System.out.print(c+" "); 
                a=b;
                b=c;
            }
            System.out.println();   
        }
    }
}
