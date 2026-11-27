import java.util.Scanner;

public class differentAgeGroup {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age of person");
        int age = sc.nextInt();

        if(age<=13){
            System.out.println("The given age is cnsider as child");

        } else if (age<=20) {
            System.out.println("the person is consider as teen");

        } else if (age<=60) {
            System.out.println("the person is consider as adult");

        }else{
            System.out.println("the person is consider as senior cetizen");
        }
    }
}
