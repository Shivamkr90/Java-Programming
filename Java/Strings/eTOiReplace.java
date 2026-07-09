//Program: Replace 'e' to 'i' in an String

import java.util.*;

public class eTOiReplace{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the word: ");
        String n = sc.nextLine();
        String result = "";

        for(int i=0; i<n.length(); i++){
            if(n.charAt(i) == 'e'){
                result += 'i';
            } else{
                result += n.charAt(i);
            }
        }
        System.out.println(result);

    }
}