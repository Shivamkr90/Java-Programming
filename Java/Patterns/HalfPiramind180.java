//Program: change-180 piramind Pattern

import java.util.*;

public class HalfPiramind180{
    public static void main(String[] args){

        try(Scanner sc = new Scanner(System.in)){

            //take input by user:
            int n;
            System.out.print("Enter rows :");
            n = sc.nextInt();

            //Outer loop:
            for(int i=1; i<=n; i++){
                
                //inner loop-> space print:
                for(int r=1; r<=n-i; r++){
                    System.out.print(" ");
                }

               //inner loop-> star print:
                for(int c=1; c<=i; c++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}
