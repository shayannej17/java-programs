import java.util.*;
public class frequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number");
        int n = sc.nextInt();
        System.out.println("Enter the frequency no. ");
        int x = sc.nextInt();
        int temp = n;
        int c =0;
        while(temp!=0){
           /*  if(temp%10 == x){
                c++;
            }*/
            int a = temp%10;
            temp = temp/10;
            if(x==a){
                c++;
            }
           
        }
        System.out.println("Frequecny of "+x+" in "+n+" "+c);
        
    
    }
    
}
