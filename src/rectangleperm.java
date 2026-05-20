import java.util.Scanner;

public class rectangleperm {
    public static void main(String[] args) {
        int a,b,c,d;
        Scanner scanner = new Scanner(System.in);

        System.out.println("enter the value of a :");
         a= scanner.nextInt();
        System.out.println("enter the value of b:");
        b= scanner.nextInt();
        System.out.println("enter the value of c:");
        c= scanner.nextInt();
        System.out.println("enter the value of d :");
        d= scanner.nextInt();
        System.out.println("the perimeter of rectangle of side  a,b ,c, d is : ");
        System.out.println(a+b+c+d);
    }
}
