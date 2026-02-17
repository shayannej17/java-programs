import java.util.*;
public class pattern17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number");
        int n = sc.nextInt();
        for(int  i=1;i<=n;i++){
            if(i==(n/2)+1){
                for(int j =1;j<=n;j++){
                    System.out.print("*");
                }

            }
            else{
                for(int  j=1;j<=n/2;j++){
                    System.out.print(" ");
                }
                if(i<=n/2){
                    for(int j=1;j<=i;j++){
                        System.out.print("*");
                    }
                    
                }
                  else if(i>(n/2)+1){
                    for(int j=1;j<=n-i+1;j++){
                        System.out.print("*");
                    }

                }
            }
            System.out.println();

            



                
            
            
           
        }
    }

    
}
