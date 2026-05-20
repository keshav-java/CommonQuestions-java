import java.util.Scanner;

public class sumofoddnumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print(" enter your number :");
        int num = scanner.nextInt();
    int sum = oddSum(num);
        System.out.println(" odd sum till "+ num +" is " + sum);
    }
    public  static int oddSum(int num){
         int i= 1;
         int sum = 0;
         while(i<= num){
             sum = sum+i;
             i+=2;
         }
        return sum ;

    }
}
