//Program: Dimond pattern

import java.util.*;

public class Dimond{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("Enter size(for Dimond Pattern): ");
            n = sc.nextInt();

            //upper case:
            //outer loop
            for(int r=0; r<n; r++){

                //inner loop-> print space
                for(int c=0; c<n-r; c++){
                    System.out.print(" ");
                }
                //inner loop->print star
                for(int c=0; c<2*r-1; c++){
                    System.out.print("*");
                }
                System.out.println();
            }

            //lower case:
            for(int r=n; r>0; r--){

                //inner loop-> print space
                for(int c=0; c<n-r; c++){
                    System.out.print(" ");
                }
                //inner loop->print star
                for(int c=0; c<2*r-1; c++){
                    System.out.print("*");
                }
                System.out.println();
            }
        }
}
}