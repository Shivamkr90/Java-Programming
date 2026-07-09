//Program: Solve an Tower of Hanoi (Puzzle):

public class TowerOfHanoi{
    //add function
    public static void towerOfHanoi(int n, String sor, String help, String dest){
        if(n == 1){

            System.out.println("Transfer disk: "+n+" from "+sor+" to "+dest);

            return;
        }
        towerOfHanoi(n-1, sor, dest, help);

        System.out.println("Transfer disk: "+n+" from "+sor+" to "+dest);

        towerOfHanoi(n-1, help, sor, dest);
    }
    //main function
    public static void main(String[] args){

        int n = 3;

        //function call
        towerOfHanoi(n, " S", " H", " D");
    }
}
//Time Complexity: O(2^n)