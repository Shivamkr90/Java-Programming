//Program: find an char(by index) in an String

public class FindCharInString{
    public static int first = -1;
    public static int last = -1;

    public static void findInd(String str, int ind, char element){

        if(ind == str.length()){

            System.out.println(first);
            System.out.println(last);

            return;
        }
        char currchar = str.charAt(ind);

        if(currchar == element){

            if(first == -1){
                first = ind;
            } else {
                last = ind;
            }
        }

        findInd(str, ind+1, element);
    }
    public static void main(String[] args){

        String str = "abaacfattapat";

        findInd(str, 0, 'a');
    } 
}

//Time Comlexity: O(n)