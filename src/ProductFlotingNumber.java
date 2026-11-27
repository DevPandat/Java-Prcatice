import java.util.Scanner;

public class ProductFlotingNumber {
    public static void main(String[]args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        float first=sc.nextFloat();
        System.out.println("enter second number");
        float second=sc.nextFloat();
        float product= first*second;
        System.out.println("product of floating number is: " + product);


    }
}
