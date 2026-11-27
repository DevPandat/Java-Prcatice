import java.util.Scanner;

public class SwapTwoNum {
    static void main() {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter first number");
        int first=sc.nextInt();
        System.out.println("enter second number");
        int second=sc.nextInt();
        System.out.println("entered number");

       System.out.println(first);
        System.out.println(second);

       System.out.println("After Swapping");


        int temp=first;
        first=second;
        second=temp;
        System.out.println(first);
        System.out.println(second);
    }
}
