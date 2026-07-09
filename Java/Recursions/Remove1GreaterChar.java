//Program: Remove an morethan char (if char > 1, "ee" remove 1e = 'e') in an string

public class Remove1GreaterChar{
    public static boolean[] map = new boolean[26];

    public static void remoDubb(String str, int ind, String newstring){

        if(ind == str.length()){

            System.out.print(newstring);

            return;
        }


        char currChar = str.charAt(ind);

        if(map[currChar - 'a']){

            remoDubb(str, ind+1, newstring);

        } else {

            newstring += currChar;
            map[currChar - 'a'] = true;
            remoDubb(str, ind+1, newstring);
        }
    }
    public static void main(String[] args) {

        String str = "abbccdee";

        remoDubb(str, 0, "");
    }

} 