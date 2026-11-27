import java.util.Scanner;

public class FibonaccSeries {

    public static void Fibonacci(int num){

        int first=0;
        int second=1;
        while(first+second<=num){

            int third= first+second;
            System.out.println(third);
            first=second;
            second=third;
        }
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter certain number upto");
        int num = sc.nextInt();
        Fibonacci(num);
    }
}
