//Program: print Eligible or not-Eligible for Vote (age bies)

import java.util.*;
public class EligibleOrNotForVote{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

            int age;
            System.out.print("Enter your age: ");
            age = sc.nextInt();

            if(canVote(age)){
                System.out.print("-> you are Eligible for Vote.");
            } else{
                System.out.println("-> you are not-Eligible for vote.");
            }
        }
        catch(Exception e){
            System.out.println("invalid input!");
        }
    }
    public static boolean canVote(int age){
        if(age>=18){
            return true;
        } else{
            return false;
        }
    }
}