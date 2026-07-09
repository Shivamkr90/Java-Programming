//Program: triangle pattern in 0 1 form:

import java.util.*;

public class Triangleby01{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("Enter Triangle size: ");
            n = sc.nextInt();

            //outer loop:
            for(int r=0; r<=n; r++){

                //inner loop:
                for(int c=0; c<=r; c++){
                    int sum = r+c;
                    if(sum % 2 == 0){
                        System.out.print("1 ");
                    }else {
                        System.out.print("0 ");
                    }
                }
                System.out.println();
            }
        }
    }
}
