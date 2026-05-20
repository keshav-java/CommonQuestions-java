import java.util.Scanner;

public class greatofthree {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.print(" enter the value of a");
        int a =scanner.nextInt();
        System.out.print("enter the value of b: ");
        float b=scanner.nextFloat();
        System.out.print("enter the value of c: ");
        int c=scanner.nextInt();
        if (a>c&& a>b){
            System.out.println(" a is greater than b and c");
        } else if (a<b&&b>c) {
            System.out.println(" b is greater than a and c");
        } else {
            System.out.println("c is greater than  a and b0");
        }

    }
}
