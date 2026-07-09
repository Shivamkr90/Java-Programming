//Program: Butterfly wings Pattern:

import java.util.*;

public class ButterflyWings{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            //user input
            int n;
            System.out.print("Enter Butterfly wing's size(Hight): ");
            n = sc.nextInt();

            //upper-half:
            //outer loop
            for(int r=1; r<=n; r++){

                //1nd part
                for(int c=1; c<=r; c++){
                    System.out.print("*");
                }
                //for space
                int space = 2*(n-r);
                for(int c=1; c<=space; c++){
                    System.out.print(" ");
                }
                //2nd part
                for(int c=1; c<=r; c++){
                    System.out.print("*");
                } 
                System.out.println();
            }

            for(int r=n; r>=1; r--){

                //1nd part
                for(int c=1; c<=r; c++){
                    System.out.print("*");
                }
                //for space
                int space = 2*(n-r);
                for(int c=1; c<=space; c++){
                    System.out.print(" ");
                }
                //2nd part
                for(int c=1; c<=r; c++){
                    System.out.print("*");
                } 
                System.out.println();
            }

        }
    }
}
