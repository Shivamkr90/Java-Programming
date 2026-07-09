//Program: opposite HalfPiramind...

import java.util.*;

public class OppoHalfPiramind{
    public static void main(String[] args){

        try(Scanner sc = new Scanner(System.in)){
            int n;

            System.out.print("Enter row :");
            n = sc.nextInt();

            for(int r=n; r>=1; r--){
                for(int c=1; c<=r; c++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
    }
}