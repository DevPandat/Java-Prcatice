import java.util.Scanner;

public class FahrenhetTocelsius {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value in fahrenheit");
        float f=sc.nextFloat();
        float celsius= (f-32)*5/9;
        System.out.println("the value of fahrenheit in celsius is = " + celsius);

    }

}
