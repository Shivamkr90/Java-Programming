//Program: Calculate totalSum of n factroil numbers

public class SumOfNFactrorialNums{
    public static int calFact(int n){

        if(n==0 || n==1){

            return 1;
        }

        int fact_n1 = calFact(n-1);
        int fact_n =  n*fact_n1;

        return fact_n;
    }
    //main function
    public static void main(String[] args){

        int n = 5;

        int ans = calFact(n);
        System.out.println(ans);
    }
}
