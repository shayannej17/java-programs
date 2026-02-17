import java.util.*;
public class basic13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr a number");
        int a  = sc.nextInt();
        System.out.println("Enter a number");
        int b = sc.nextInt();
        System.out.println("Enter a number");
        int c = sc.nextInt();
        if(Math.sqrt(Math.pow(a,2)+Math.pow(b,2)) == c){
            System.out.println("True");
        }
        else if(Math.sqrt(Math.pow(b,2)+Math.pow(c,2)) ==a ){
            System.out.println("True");
        }
        else if(Math.sqrt(Math.pow(a,2)+Math.pow(c,2)) == b){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }
       


    }
    
}
