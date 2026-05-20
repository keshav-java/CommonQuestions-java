import java.util.Scanner;

public class posneg {
    public static void main(String[] args) {
        Scanner scanner =new Scanner (System.in);

        System.out.println("enter your number :");
       int  a=scanner.nextInt();
       if(a>=1){
           System.out.println("this is positive number");
       } else if (a<=1) {
           System.out.println("this is negative number");
       } else if (a==0) {
           System.out.println("you entered zero");

       }
    }
}
