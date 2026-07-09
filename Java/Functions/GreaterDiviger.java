//Program: Find Greater Diviser number
import java.util.*;

public class GreaterDiviger{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

            int a, b;
            System.out.print("Enter a: ");
            a = sc.nextInt();
            System.out.print("Enter b: ");
            b = sc.nextInt();

            System.out.println("Greater Diviger is: " +greaterDiv(a, b));
        }
        catch(Exception e){
            System.out.println("invalid input!");
        }
    }
    public static int greaterDiv(int a, int b){
        while(b !=0 ){
            int remainder = a%b;
            a = b;
            b = remainder;
        }
        return a;
    }
}