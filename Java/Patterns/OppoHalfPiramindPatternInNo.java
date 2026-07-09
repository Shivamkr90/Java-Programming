//Program: opposite half piramind pattern(in number form 1-n)

import java.util.*;

public class OppoHalfPiramindPatternInNo{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("Enter rows: ");
            n = sc.nextInt();

            for(int r=1; r<=n; r++){

                //inner loop:
                for(int c = 1; c <= n-r+1; c++){
                    System.out.print(c);
                }
                System.out.println();
            }

        }
    }
}