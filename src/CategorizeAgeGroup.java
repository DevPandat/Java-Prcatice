import java.util.Scanner;

public class CategorizeAgeGroup {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the age ");
        int age=sc.nextInt();

        if(age<13){
            System.out.println(age + " is consider as child");
        }else if(age<20){
            System.out.println(age + " is consider as teen");
        } else if (age<60) {
            System.out.println(age + " is consider as adult");
        }else{
            System.out.println(age + " is consider as senior cetizens");
        }
    }
}
