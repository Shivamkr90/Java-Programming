//Program: Print all Posible subsequience of an String:

public class SubsequenceOfAnString{
    //create function
    public static void subsequences(String str, int ind, String newstring){

        if(ind == str.length()){
            System.out.println(newstring);
            return;
        }

        char currChar = str.charAt(ind); 

        //to be
        subsequences(str, ind+1, newstring+currChar);
        //not to be
        subsequences(str, ind+1, newstring);
    }
    //add main function
    public static void main(String[] args){

        String str =  "abc";

        //function call
        subsequences(str, 0, "");
    }
}
//Time complexity: O(2^n).
