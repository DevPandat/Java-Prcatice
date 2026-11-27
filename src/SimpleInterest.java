import java.util.Scanner;

public class SimpleInterest {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the principle");
        double p = sc.nextDouble();

        System.out.println("enter the time");
        double t = sc.nextDouble();

        System.out.println("enter the rate");
        double r = sc.nextDouble();

        double interest= p*t*r/100;
        System.out.println("Total interest is " + interest);
        System.out.println("Total money including principle is: " + p+interest);


    }
}
