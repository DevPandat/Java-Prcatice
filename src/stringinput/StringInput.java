package stringinput;

import java.util.Scanner;

public class StringInput {
    static void main() {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your name");
        String name =sc.nextLine();
        System.out.println("Hello Mr : " + name);



    }
}
