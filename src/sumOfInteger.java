import java.util.Scanner;

public class sumOfInteger {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" enter your value :");
        int num = scanner.nextInt();
        int Sum = sum(num);
        System.out.println("sum of digits is "+ Sum);
    }
    public  static int  sum(int num){
        int sum = 0;
        while(num> 0){
            sum = sum + num%10;
            num =num/10;

        }
        return sum;

    }
}
