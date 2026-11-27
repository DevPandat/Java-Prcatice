import java.util.Scanner;

public class MaxMinInArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size");
        int size= sc.nextInt();

        
        int Arr[] = new int[size];
        //element array me dalna h
        System.out.println("enter array element");
        for (int i=0;i<size;i++){
            Arr[i]= sc.nextInt();

        }//yaha max check krnge
        int max= Arr[0];
        for (int i=0;i<size;i++){

            if (max<Arr[i]){
                max=Arr[i];
            }

        }

        System.out.println("Maximum in array :- " + max);

        int min = Arr[0];
        for (int i=0;i<size;i++){
            if (min>Arr[i]){
                min=Arr[i];
            }

        }
        System.out.println("Minimum in array :- " + min);

        
    }

    }
