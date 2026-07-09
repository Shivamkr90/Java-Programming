//Program: Calculate Square X^n (Stack n):

public class CalculateSquare{
    public static int calPower(int x, int n){

        if(x==0){      //base case 1

            return 0;
        }
        if(n==0){     //base case 2

            return 1;
        }
        //work
        int xpowNM1 = calPower(x, n-1);
        int xpowN = x *  xpowNM1;

        return xpowN;
    }
    //main function
    public static void main(String[] args) {

        int x = 2, n = 5;

        int ans = calPower(x, n);
        System.out.println(x +"^" +n +" = " +ans);
    }
}