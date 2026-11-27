import java.util.Scanner;

public class AreaOftriangle {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter the breadth of triangle");
        double b=sc.nextDouble();
        System.out.println("enter the height of triangle");
        double h=sc.nextDouble();

        double area= (double) 1 /2*b*h;
        System.out.println("area of triangle is: " + area);

    }
}
