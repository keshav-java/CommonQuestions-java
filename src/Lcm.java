import java.util.Scanner;

public class Lcm {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        System.out.println("enter your first number :");
        int one =scanner.nextInt();
        System.out.println("enter your second number :");
        int second =scanner.nextInt();
        int lcm = lcm(one, second);
        System.out.println(" lcm of the number is "+ lcm);
    }

    public  static  int lcm( int first , int second){
        int i =1;
        while ( true){
        int factor = first*i;
            if(factor%second==0){
                return factor;
            }


            i++;
        }

    }
}
