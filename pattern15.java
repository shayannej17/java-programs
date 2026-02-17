import java.util.*;
public class pattern15 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        int x= n/2 +1;
        int y = n/2;


        for(int  i=1;i<=x;i++){
            int space = x-i;
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            int t = (2*i)-1;
            int temp =i;
            
            for(int j =1;j<=(t/2)+1;j++){
                System.out.print(temp);
                temp+=1;
            }
             temp--;
            for(int j =1;j<=(t/2);j++){
                temp-=1;
                System.out.print(temp);               
            }
            System.out.println();

        }
        for(int  i=y;i>=1;i--){
            int space = y-i;
            System.out.print(" ");
            for(int j =1;j<=space;j++){
                System.out.print(" ");
            }
            int t = (2*i)-1;
            int temp =i;
           
            for(int j =1;j<=(t/2)+1;j++){
                System.out.print(temp);
                temp+=1;
            }
            temp--;
            for(int j =1;j<=(t/2);j++){
                temp-=1;
                System.out.print(temp);              
            }
            System.out.println();

        }

    }
}
