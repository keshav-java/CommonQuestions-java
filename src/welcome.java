import java.util.Scanner;

public class welcome {
    public static void main(String[] args) {
        System.out.print("enter your name :");
     Scanner input= new Scanner(System.in);
     String name = input.nextLine();
        System.out.println("  welcome to home"+name+ " home");
    }
}
