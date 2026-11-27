import java.util.Scanner;

public class SumOfDigit {

    public static int SumDigit(int num){

        int sum = 0;
        while(num>0){

            sum= sum+num%10;
            num= num/10;
        }
        return sum;

    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter digit");
        int num = sc.nextInt();
        int result= SumDigit(num);
        System.out.println(result);
    }
}
