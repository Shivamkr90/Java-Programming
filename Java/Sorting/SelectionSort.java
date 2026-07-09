//Program: use Selection sort to sort(In Asending order):

public class SelectionSort{
    public static void main(String[] args){
        int arr[] = {8,7,3,2,1};

        //selection sort
        // Time Complexity = O(n^2)
        for(int i=0; i<arr.length-1; i++){
            int smallest = i;

            for(int j=i+1; j<arr.length; j++){
                if(arr[smallest] > arr[j]){
                    smallest = j;
                }
            }
            //swap
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        //function call
        seleSort(arr);
    }
    //creating function
    public static void seleSort(int arr[]){
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] +"\t");
        }
    }
}