//Program: calculate sum of 1-n odd numbers:

import java.util.*;

public class SumOf1tonOddNo{
    //main function
    public static void main(String[] args){

        try(Scanner sc = new Scanner(System.in)){

            //user input
            int n;
            System.out.println("calculate sum of 1-n odd number's:");
            System.out.print("Enter n: ");
            n = sc.nextInt();

            //function call
            System.out.print("the sum is: " +caloddSum(n));
        }
        //if user give wrong input
        catch(Exception e){
            System.out.println("invalit input!");
        } 
    }
    //function sum of 1-n odd num
    public static int caloddSum(int n){
        int sum = 0;
        for(int i=1; i<=n; i++){
            if(i % 2 != 0){
                sum += i;
            }
        }
        return sum;
    }
}