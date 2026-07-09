//Program: Print n-Fibonachi number's:

import java.util.*;
public class nthFibonachi{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

            int n;
            System.out.print("Enter n (for Fibonnachi no.): ");
            n = sc.nextInt();

            //function call
            nFibonachi(n);
        }

        catch(Exception e){
            System.out.println("invalid input!");
        }
    }

    //add function
    public static void nFibonachi(int n){
        int a = 0;
        int b = 1;
        System.out.println("Fibonachi serie's is: ");

        for(int i = 0; i<n; i++){

            System.out.print(a+"\t");

            int next = a+b;
            a = b;
            b = next;
        }
    }
}
