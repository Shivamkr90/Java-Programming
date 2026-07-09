// Program: Add Array then serch an no. in the array

import java.util.*;
public class SearchAnNo
{
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int size = sc.nextInt();
        int numbers[] = new int[size];

        System.out.print("Enter aray's: ");
        for (int i = 0; i < size; i++)
        {
            numbers[i] = sc.nextInt();
        }

        System.out.print("Search the array: ");
        int x = sc.nextInt();

        for (int i = 0; i < numbers.length; i++)
        {
            if (numbers[i] == x)
            {
                System.out.println("->index(0-n)\nfound the array at index is: " + i);
            }
        }
        sc.close();
    }
}
