import java.util.*;
public class pattern6 {
    public static void main(String[] args) {
        Scanner sc=  new Scanner(System.in);
        System.out.println("Enter a number");
        int n =sc.nextInt();
        int x = (n/2)+1;
        int y = n/2;
        for(int i=1;i<=x;i++){
            for(int j=i;j<=x;j++){
                System.out.print("*");
            }
            int space = (2*i)-1;
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=i;j<=x;j++){
                System.out.print("*");
            }
            System.out.println();   
        }
        for(int i=y;i>=1;i--){
            for(int j=i;j<=x;j++){
                System.out.print("*");
            }
            int space = (2*i)-1;
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            for(int j=i;j<=x;j++){
                System.out.print("*");
            }
            System.out.println();
            
        }
       
    
    
}
}
