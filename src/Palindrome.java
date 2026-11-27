import java.util.Scanner;

/**public class Palindrome {


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the number");
        int num = sc.nextInt();
        System.out.println(num);

        int newNum = 0;
        int original = num;

        while (num>0){
            int reverse = num%10;
            newNum = newNum*10+reverse;
            num= num/10;
            System.out.println(newNum);
        }

            if (original==newNum){
                System.out.println("number is palindrome");
            }else{
                System.out.println("number is not palindrome");
            }


    }
}**/

public class Palindrome {

    public static void palindromeNo(int num) {

        int newNum = 0;
        int original = num;


        while (num > 0) {
            int digit = num % 10;
            newNum = newNum * 10 + digit;
            num = num / 10;
        }

        System.out.println("Reverse of your original number is " + newNum);

        if (original == newNum) {
            System.out.println("number is palindrome");
        } else {
            System.out.println("number is not palindrome");
        }

    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your number");
        int num = sc.nextInt();
        palindromeNo(num);




    }


}