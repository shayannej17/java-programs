import java.util.*;
public class basic7{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num = sc.nextInt();
        int temp = num;
        int c = 0;
        while (temp!=0){
            int a = temp%10;
            c++;
            temp = temp/10;    
        }
        int x = (int)(Math.pow(10,c-1));
        while(num!=0){
            int b = num/x;
            System.out.println(b);
            num = num %x;
            x=x/10;
        }
    }
}
