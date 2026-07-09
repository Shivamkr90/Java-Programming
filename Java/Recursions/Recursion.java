//Program: Print all Posible unique subsequence of an String:

import java.util.HashSet;
public class Recursion{
    //create function
    public static void UnicOfAnsubsequences(String str, int ind, String newstring, HashSet<String> set){

        if(ind == str.length()){
            if(set.contains(newstring)){
                return;
            } else{
                System.out.println(newstring);
                set.add(newstring);
                return;
            }
        }
        char currChar = str.charAt(ind); 

        //to be
        UnicOfAnsubsequences(str, ind+1, newstring+currChar, set);
        //not to be
        UnicOfAnsubsequences(str, ind+1, newstring, set);
    }
    //add main function
    public static void main(String[] args){
        HashSet<String> set = new HashSet<>();
        String str =  "aaa";
        //function call
        UnicOfAnsubsequences(str, 0, "", set);
    }
}
//Time complexity: O(2^n).