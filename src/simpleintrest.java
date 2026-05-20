import java.util.Scanner;

public class simpleintrest {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println(" enter your amount");
        int principle;
        principle=scanner.nextInt();
        System.out.println("enter your rate ;");
        int rate;
        rate=scanner.nextInt();
        System.out.println(" borrowing money years");
        float years;
        years= scanner.nextFloat();
        float interest =(principle *rate *years)/100;
        System.out.println(interest);
    }
}
