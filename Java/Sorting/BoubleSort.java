//Program: Use Bouble sort to sort(in Assending order):

public class BoubleSort{
    public static void main(String[] args){
        int arr[] = {8,7,3,2,1};

        //bouble sort:
        //Time Complexity = O(n^2)
        for(int i=0; i<arr.length-1; i++){       //n-1
            for(int j=0; j<arr.length-i-1; j++){
                if(arr[j] > arr[j+1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        //function call
        printArr(arr);

    }
    //creating function
    public static void printArr(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] +"\t");
        }
    }
}
