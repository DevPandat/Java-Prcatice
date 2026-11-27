import java.util.Scanner;

public class sumOddNumber {

    public static int OddSum(int num){

        int i=1;
        int sum= 0;
        while (i<=num){

            sum= sum+i;
            i+=2;
        }
        return sum;
    }

    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the number");
        int num = sc.nextInt();
        int result = OddSum(num);
        System.out.println(result);
    }
}
