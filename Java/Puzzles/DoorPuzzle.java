/*Program: solve an Door Puzzle(nth door open in starting,
nth key for the nth door which are indepandent to open or close the doors
if going to use key then lastly how many doors are opened currently)*/

import java.util.*;
public class DoorPuzzle{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Total Door: ");
        int d = sc.nextInt();

        for(int i=1; i*i<=d; i++){
            System.out.print(i*i +"\t");
        }
        sc.close();
    }
}