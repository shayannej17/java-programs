import java.util.*;
public class pattern10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        if(n%2==0){
            for(int i=1;i<2;i++){
                for(int j =1;j<=n/2;j++){
                    System.out.print(" ");
                }
                System.out.println("*");
            }
           
            int t =n/2;
            for(int i=1;i<=t;i++){
                int space = t-i;
                for(int j =1;j<=space;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                int space1 = (2*i)-1;
                for(int j =1;j<=space1;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();

            }

             for(int i=t;i>=1;i--){
                int space = t-i;
                for(int j =1;j<=space;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                int space1 = (2*i)-1;
                for(int j =1;j<=space1;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();

            }
             for(int i=1;i<2;i++){
                for(int j =1;j<=n/2;j++){
                    System.out.print(" ");
                }
                System.out.println("*");
            }



        }
        else{
            int x = (n/2);
            int y = (n/2)-1;

             for(int i=1;i<2;i++){
                for(int j =1;j<=n/2;j++){
                    System.out.print(" ");
                }
                System.out.println("*");
            }
             for(int i=1;i<=x;i++){
                int space = x-i;
                for(int j =1;j<=space;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                int space1 = (2*i)-1;
                for(int j =1;j<=space1;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();

            }
             for(int i=y;i>=1;i--){
                int space = i;
                for(int j =y;j>=space;j--){
                    System.out.print(" ");
                }
                System.out.print("*");
                int space1 = (2*i)-1;
                for(int j =1;j<=space1;j++){
                    System.out.print(" ");
                }
                System.out.print("*");
                System.out.println();




            }
        for(int i=1;i<2;i++){
                for(int j =1;j<=n/2;j++){
                    System.out.print(" ");
                }
                System.out.println("*");
            }
        }
    

    }
}
