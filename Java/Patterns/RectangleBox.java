//Program: Rectangle Box pattern:-

import java.util.*;

public class RectangleBox{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n, m;

            System.out.println("Enter The Rectangle Box Size...");
            System.out.print("Enter row:");
            n = sc.nextInt();

            System.out.print("enter column:");
            m = sc.nextInt();

            for(int r = 1; r<=n; r++){

                for(int c = 0; c<m; c++){
                    System.out.print("*");
                }
                System.out.println();
            }
        } 
    }
}