//Proram: Hallo Box pattern:

import java.util.*;

public class HalloBox{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int n, m;

            System.out.println("Enter the Hallo Box Size:");

            System.out.print("enter row: ");
            n = sc.nextInt();

            System.out.print("enter column: ");
            m = sc.nextInt();

            for(int r = 1; r<=n; r++){

                for(int c=1; c<=m; c++){

                    if(r==1 || c==1 || r==n || c==m){
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
                System.out.println();
            }

        }
    }
}
