import java.util.Scanner;

public class Patternprinting {

  /**  static void main(String[] args) {
        for (int i=0;i<5;i++){
            System.out.print("*");
            for (int j=0; j<i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }**/


  static void pattern(int num) {

      int i=0;
      //int j=0;
      while(i<num){
          //System.out.print("*");
          int j=0;
          while (j<i){
              System.out.print("*");
              j++;
          }
          System.out.println();
          i++;
      }

  }

    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("enter number");
        int num = sc.nextInt();
        pattern(num);
    }

}




