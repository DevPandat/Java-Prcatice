import java.util.Scanner;

public class ReverseDigit {

    public static int Reverse(int num){

        int newNum = 0;
        while (num>0){

            int digit = num%10;
            newNum = newNum*10+digit;
            num=num/10;
        }
        return newNum;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter Digit");
        int num = sc.nextInt();
        int result = Reverse(num);
        System.out.println(result);



    }
}
