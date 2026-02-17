import java.util.*;
public class basic2 {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your marks");
        int mark = sc.nextInt();
        if(mark>90){
            System.out.println("Excellent");
        }
        else if(mark>80 && mark<90){
            System.out.println("Good");
        }
        else if(mark >70 && mark<80){
            System.out.println("Fair");
        }
        else if(mark>60 && mark<70){
            System.out.println("Meets exception");
        }
        else{
            System.out.println("Below par");
        }
        

    }
    
}
