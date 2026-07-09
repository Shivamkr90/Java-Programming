//Program: Add data than search an element:

import java.util.*;
public class DataAddAndFind{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter raw size: ");
        int row = sc.nextInt();

        System.out.print("Enter column size: ");
        int col = sc.nextInt();

        System.out.println("\nAdd your data(by row & column formate): ");
        int numbers [][] = new int[row][col];

        //input rows
        for (int i=0; i<row; i++){
            //input column
            for(int j=0; j<col; j++){
                numbers [i][j] = sc.nextInt();
            }
        }
        System.out.println("\nEnter x (for serch any no.): ");
        int x = sc.nextInt();

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                if(numbers [i][j] == x){
                    System.out.println("\nx found in index at-> (" + i + ", " + j + ")\n(index 0-n)");
                }
            }
        }
        sc.close();
    }
}