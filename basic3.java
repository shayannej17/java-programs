import java.util.*;
public class basic3 {
    public static void main(String[] args) {
        
    
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number of no.s to be input ");
    int t = sc.nextInt();
    for(int i=1;i<=t;i++){
        System.out.println("Enter  number");
        int n = sc.nextInt();
        int c = 0;
        for(int j=1;j<=n;j++){
            if(n%j==0){
                c++;
            }}
            if(c==2){
                System.out.println("Prime number");
            }
            else{
                System.out.println("Not prime number");
            }
        
    }
    
}
}