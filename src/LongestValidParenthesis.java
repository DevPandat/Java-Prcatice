import java.util.Scanner;

public class LongestValidParenthesis {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the string");
        String s = sc.nextLine();

        int count = 0;
        int close = 0;
        int max = 0;


        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                count++;
            } else {
                close++;
            }

            if (count == close) {
                max = Math.max(max, count * 2);
            }

            if (close > count) {
                count = 0;
                close = 0;
            }
        }

        count = 0;
        close = 0;


        for (int i = s.length() - 1; i >= 0; i--) {

            if (s.charAt(i) == '(') {
                count++;
            } else {
                close++;
            }

            if (count == close) {
                max = Math.max(max, count * 2);
            }

            if (count > close) {
                count = 0;
                close = 0;
            }
        }

        System.out.println("Longest Valid Parentheses Length: " + max);

        sc.close();
    }
}