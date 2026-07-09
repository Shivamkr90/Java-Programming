//Program: check Array is sorted or not(if True = Sorted & False = UnSorted)

public class ArraySortedOrNot{
    public static boolean isSorted(int arr[], int ind){

        if(ind == arr.length-1){
            return true;
        }

        if(arr[ind] < arr[ind+1]){
            return isSorted(arr, ind+1);
        } else{
            return false;
        }
    }
    //main function
    public static void main(String[] args) {

        int arr[] = {2, 5, 7};
        System.out.println(isSorted(arr, 0));
    }
}