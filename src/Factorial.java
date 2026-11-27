import java.util.Scanner;

public class Factorial {

    public static long factorialNo(int num){

        long fact=1;
        int i = 1;
        while(i<=num){
            fact = fact*i;
            i++;
        }
        return fact;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number ");
        int num = sc.nextInt();

        long result= factorialNo(num);
        System.out.println(result);
    }
}
