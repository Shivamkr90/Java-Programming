//Program: Print n Fibonachi numbers:

public class nFibonachiNums{
    public static void printNFibo(int a, int b, int n){

        if(n==0){

            return;
        }
        int c = a+b;

        System.out.print(c +"\t");
        printNFibo(b, c, n-1);

    }
    //add main function
    public static void main(String[] args) {

        int a = 0, b = 1;
        System.out.print(a +"\t");
        System.out.print(b +"\t");

        int n = 10;

        printNFibo(a, b, n-2);
    }
}