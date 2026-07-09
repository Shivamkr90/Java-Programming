//Program: Triangle pattern(number 1-n)

import java.util.*;

public class TriangleNoPattern{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            //input by user:
            int n;
            System.out.print("Enter rows(for rectangle size): ");
            n = sc.nextInt();

            //outer loop:
            for(int r=1; r<=n; r++){

                //Inner loop:
                for(int c=1; c<=r; c++){
                    System.out.print(c +" ");
                }
                System.out.println();
            }
        }
    }
}
