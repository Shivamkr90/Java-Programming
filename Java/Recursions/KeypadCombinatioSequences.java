//Program: print all Posible keypad combination Sequences:

public class KeypadCombinatioSequences{
    public static String[] keypad = {".", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tu", "vwx", "yz"};

    public static void main(String str, int ind, String Combination){

        if(ind == str.length()){

            System.out.println(Combination);

            return;
        }
        char currChar = str.charAt(ind);
        String maping = keypad[currChar - '0'];

        for(int i=0; i<maping.length(); i++){

            main(str, ind+1, Combination+maping.charAt(i));
        }
    }
    //add main function
    public static void main(String[] args) {

        String str = "23";
        //function call
        main(str, 0, "");
    }
}
