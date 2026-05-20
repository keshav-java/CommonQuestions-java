import java.util.Scanner;

public class bitand {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("enter the first no");
        int one = scanner.nextInt();
        System.out.println("enter the  second no");
        int two = scanner.nextInt();
        int result = one ^ two;
        System.out.println("result is " + result);
    }
}
