import java.util.Scanner;
public class aouserinput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a;
        int b;
        System.out.println("Enter the value of a :");
        a= scanner.nextInt();
        System.out.println("Enter the value of b ;");
        b = scanner.nextInt();
        System.out.println(a+b);
        System.out.println(a*b);
        System.out.println(a-b);
        System.out.println(a/b);
        System.out.println(a%b);
        float x;
        float y;
        System.out.println("enterb the value of x :");
        x= scanner.nextFloat();
        System.out.println("enter the value of y: ");
        y= scanner.nextFloat();
        System.out.println(x*y);

    }
}

