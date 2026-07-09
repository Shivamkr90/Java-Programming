//Program: Find greater no. (between no.1 and no.2)

public class GreaterNo{
    public static void main(String[] agas){

        int result = greaterNum(7, 9);
        
        System.out.println("Greter num is: " +result);

    }
    public static int greaterNum(int a, int b){
        if(a>b){
            return a;
        }else{
            return b;
        }
    }
}