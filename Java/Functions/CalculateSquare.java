//Program: calculate Power Square (X^N)

import java.util.*;

public class CalculateSquare{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

            int x, n;
            System.out.println("For X^n...");
            System.out.print("(Base) Enter x: ");
            x = sc.nextInt();
            System.out.print("(Power) Enter n: ");
            n = sc.nextInt();

            System.out.print( "The Square is-> "+x + "^" + n + " = " +Power(x, n));

        }
        catch(Exception e){
            System.out.println("invalid input!");
        }
    }

    public static long Power(int x, int n){
        long result = 1;
        for(int i=1; i<=n; i++){
            result = result * x;
        }
        return result;
    }
}