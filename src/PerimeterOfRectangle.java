import java.util.Scanner;

public class PerimeterOfRectangle {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the side A,B,C,D");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();

        int perimeter=a+b+c+d;
        System.out.println("perimeter of rectangle is " + perimeter);


    }
}
