import java.util.Scanner;

public class grades {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter your grade :");
        float grade= scanner.nextFloat();
        if (grade>=90)
        {
            System.out.println("you are A");
        } else if (grade>=75) {
            System.out.println(" you got B");

        } else if (grade>=60) {
            System.out.println("you got C");

        } else if (grade>=33) {
            System.out.println("you got D");
        } else  {
            System.out.println("you are failed ") ;
        }
    }
}
