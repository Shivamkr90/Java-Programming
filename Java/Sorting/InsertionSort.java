//Program: Insertion sort to sort(In Assending order)

public class InsertionSort{
    public static void main(String[] srgs){

        int arr[] = {8, 7, 3, 2, 1};

        //insertion sort
        //Time complexity = O(n^2)
        for(int i=0; i<arr.length; i++){
            int current = arr[i];
            int j = i-1;

            while(j >= 0 && current < arr[j]){
                arr[j+1] =  arr[j];
                j--;
            }
            //placement
            arr[j+1] = current;
        }
        //function call
        inseSort(arr);

    }
    //add function
    public static void inseSort(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] +"\t");
        }
    }
}