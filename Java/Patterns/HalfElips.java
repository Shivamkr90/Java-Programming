//Program: Half Elips pattern

import java.util.*;

public class HalfElips{
    public static void main(String[] args){

        try(Scanner sc = new Scanner(System.in)){

            //take input by user:
            int n;
            System.out.print("Enter Size (Half Elip's): ");
            n = sc.nextInt();

            //Outer loop:
            for(int i=1; i<=n; i++){
                
                //inner loop-> space print:
                for(int r=1; r<=(n-i); r++){
                    System.out.print(" ");

                    //inner loop-> star print:
                    for(int c=1; c<=i; c++){
                        System.out.print("*");
                    }
                }
                System.out.println();
            }
        }
    }
}