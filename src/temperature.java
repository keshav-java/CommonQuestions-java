import java.util.Scanner;

public class temperature {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("welcome to temperature convertor");
        System.out.println("enter your temp  in f :");
         float f = scanner.nextFloat();
         float cel = (f-32)*5/9;
        System.out.println("your temperature is  C :"+ cel);
    }
}
