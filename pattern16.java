import java.util.*;


public class pattern16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        for(int i=1;i<=n-1;i++){
            for(int j=1;j<=i;j++){ 
                System.out.print(j+ " ");
            }
            int space = 2*(n-i)-1;
            for(int j =1;j<=space;j++){
                System.out.print("  ");
            }
            int temp =i;
            for(int j =1;j<=i;j++){
                System.out.print(temp+" ");
                temp--;

                      
            }  
            System.out.println();
        }
        for(int  i=1;i<=n;i++){
            System.out.print(i+ " ");
        }
        for(int i=n-1;i>=1;i--){
            System.out.print(i+" ");
        }

    }
    
}
