import java.util.*;


public class basic10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENter a number");
        int n = sc.nextInt();
        int temp =n;
        System.out.println("Enter the no. of times to rotate");
        int r = sc.nextInt();
        int c= 0;
        while(temp!=0){
            int a = temp%10;
            c++;
            temp = temp/10;
        }
        if (r>0){
            int div = (int)Math.pow(10,r);
            int a = n%div;
            int b = n/div;
            int x = a*(int)Math.pow(10,(c-r)) + b;
            System.out.println(x);
        }
        else{
            int p = -r;
            int div = (int)Math.pow(10,c-p);
            int a = n%div;
            int b = n/div;
            int x = a*(int)Math.pow(10,p) +b;
            System.out.println(x);


        }
    
    }
    
}
