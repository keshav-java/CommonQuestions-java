import java.util.Scanner;

public class compoundinterest {
    public static void main (String []args )
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("welcome to compound interset  calculator");
        System.out.println(" enter your amount");

        int principle;
        principle=scanner.nextInt();
        System.out.println("enter your rate ;");
        int rate;
        rate=scanner.nextInt();
        System.out.println(" borrowing money years");
        float years;
        years= scanner.nextFloat();
        double compoundinte=principle * Math.pow((1+rate/100), years);
        System.out.println(compoundinte);






    }
}
