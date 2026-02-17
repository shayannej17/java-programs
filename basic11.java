import java.util.*;
public class basic11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number");
        int n1 = sc.nextInt();
        System.out.println("Enter 2nd number");
        int n2 = sc.nextInt();
        int a =n1;
        int b =n2;
        while(n1%n2!=0){
            int t  = n1%n2;
            int temp =n1;
            n1=n2;
            n2=t;
            t=temp;
        }
        int gcd =n2;
        int lcm = (a*b)/gcd;
        System.out.println(" GCD of 2 numbers is "+ gcd);
        System.out.println(" LCM of 2 numbers is" + lcm);   
            }       
        }
       
        
    
    
    

