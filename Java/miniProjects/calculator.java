import java.util.*;

public class calculator{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){
        int a, b, choice;

        System.out.print("Enter Number1.: ");
        a = sc.nextInt();
        System.out.print("Enter Number2.: ");
        b = sc.nextInt();

        System.out.print("\n-> 1.for Addition!\n-> 2.for Subtraction!\n-> 3.for Multiplication!\n-> 4.for Division!\n-> 5. for Modulus!\n");

        System.out.print("\nEnter your choice...: ");
        choice = sc.nextInt();

        switch (choice) {
            case 1->
            System.out.println("Sum is: "+(a+b));

            case 2->
            System.out.println("Addition is: " +(a-b));
            
            case 3->
            System.out.println("Multiplication is: " +(a*b));
            
            case 4->
            System.out.println("Divition is: " +((double) a/b));
            
            case 5->
            System.out.println("Module is: " +(a%b));

            default->
            System.out.println("invali choice!");
        }
    }
    }
}