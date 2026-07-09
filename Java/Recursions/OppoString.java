//Program: Opposite String (Hello-olleH)

public class OppoString{
    public static void oppoStr(String str, int ind){
        if(ind == 0){

            System.out.print(str.charAt(ind));

            return;
        }
        System.out.print(str.charAt(ind));
        oppoStr(str, ind-1);
    }
    public static void main(String[] args) {

        String str = "HELLO";
        oppoStr(str, str.length()-1);
    }
}

//time complexity: O(n)
