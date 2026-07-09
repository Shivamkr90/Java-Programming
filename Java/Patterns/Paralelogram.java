//Program: Paralelogram Pattern

import java.util.*;

public class Paralelogram{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("Enter size(for paralelogram pattern): ");
            n = sc.nextInt();

            //outer loop:
            for(int r=0; r<n; r++){

                //inner loop-> print space
                for(int c=0; c<n-r; c++){
                    System.out.print(" ");
                }
                
                //inner loop-> print *
                for(int j=0; j<n; j++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}