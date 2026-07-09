//print Circle circumference

import java.util.*;

public class CalcuCircumference{
    public static void main(String[] args){
        try(Scanner sc = new Scanner(System.in)){
        float r;
        System.out.print("Enter radius: ");
        r = sc.nextFloat();

        System.out.print("the circumference is: " +circumFerence(r));

        }
        catch(Exception e){
            System.out.print("invalid input!");
        }
    }

    public static double circumFerence(float r){
        return 2*Math.PI*r;
    }
}