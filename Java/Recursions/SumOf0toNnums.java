//Program: Calculate totalsum of 0-n natural numbers:

public class SumOf0toNnums{
    public static void main(String[] args){

        NnaturalSum(1, 5, 0);
    }

    //add function
    public static void NnaturalSum(int i, int n, int sum){
        if(i==n){

            sum +=i;
            System.out.println(sum);
            
            return;
        }
        sum +=i;
        NnaturalSum(i+1, n, sum);
    }
}
