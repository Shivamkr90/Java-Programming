//Program: Add numbers & find Max & Min element in an array

import java.util.*;

public class FindMaxMinNo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter numbers size (Total no.)': ");
        int size = sc.nextInt();
        int number[] = new int [size];

        System.out.println("Enter the " +size+ " number's: ");
        //input
        for(int i=0; i<size; i++){
            number[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        for(int i=0; i<number.length; i++){
            if(number[i]>max){
                max = number[i];
            }
            if(number[i]<min){
                min = number[i];
            }
        }
        System.out.println("\nLargest num is: " +max);
        System.out.println("Smallest num is: " +min);
    }
}