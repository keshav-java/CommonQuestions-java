import java.util.Scanner;

public class multiplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" welcome");
        System.out.println(" enter your number :");
        int num = scanner.nextInt();
        printTable(num);
    }
    public static void printTable(int num){
     int i = 1;
     while ( i<=10){
         System.out.println( num + " x" + i + " = "+ ( num* i));
         i++;
     }
    }
}
