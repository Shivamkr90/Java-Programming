//Program: move char 'x' in the last of an String

public class AppendCharInString{
    public static void moveChar(String str, int ind, int count, String newstring){

        if(ind == str.length()){

            for(int i=0; i<count; i++){
            newstring += 'x';
        }
            System.out.print(newstring);
            return;
        }

        char currChar = str.charAt(ind);
        if(currChar == 'x'){
            count ++;
            moveChar(str, ind+1, count, newstring);
        } else{
            newstring += currChar;
            moveChar(str, ind+1, count, newstring);
        }
    }
    //add main function
    public static void main(String[] args) {
        String str = "axbxxcdx";
        moveChar(str, 0, 0, "");
    }
}
