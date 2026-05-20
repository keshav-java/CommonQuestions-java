import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("enter your age :");
        int age = scanner.nextInt();
        if (age >= 60 ) {
            System.out.println("you are a senior");
        } else if ( age>=20) {
            System.out.println("you are  an adult");
        } else if ( age>=13) {
            System.out.println("you are a teen");

        } else if (age <= 13 && age==0 ) {
            System.out.println("you are a child");
        } else {
            System.out.println("you are not born yet");
        }

    }
}
