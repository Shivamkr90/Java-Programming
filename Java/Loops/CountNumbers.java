//Program: Add numbers and count positive, negative & zero numers:

import java.util.*;
public class CountNumbers{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){

        int positive, negative, zero, choice;
        positive = 0;
        negative = 0;
        zero = 0;
        do{
            System.out.print("Add number's(one by one): ");
            int num = sc.nextInt();

            if(num<0){
                negative++;
            }else if(num>0){
                positive++;
            } else {
                zero++;
            }
            System.out.println("-> if Add more number's? (1 = yes or 0 = no): ");
            choice = sc.nextInt();
        }while(choice == 1);

        System.out.println("Total positive number's is: " +positive);
        System.out.println("Total negative number's is: " +negative);
        System.out.println("Total zero number's is: " +zero);
        }
        catch(Exception e){
            System.out.println("invalid input!");
        }
    }
}