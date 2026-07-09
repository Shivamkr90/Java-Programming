//Program: Half piramind Pattern

import java.util.*;

public class HalfPiramind{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("enter rows (for Half Piramind size): ");
            n = sc.nextInt();

            for(int r = 1; r<=n; r++){

                for(int c=1; c<=r; c++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
    }
}