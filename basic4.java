import java.util.*;
public class basic4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter high limit");
        int high = sc.nextInt();
        System.out.println("Enter low limit");
        int low = sc.nextInt();
        for(int i =low ; i<=high;i++){
            int c =0;
            for(int j =1;j<=i;j++){
                if(i%j==0){
                    c++;
                }}
                if(c==2){
                    System.out.println("prime number");
                }
                else{
                    System.out.println("Not prime number");
                }

            

        }

    }
    
}
