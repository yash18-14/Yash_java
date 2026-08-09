import java.util.*;
public class leetcodeSorting{
    public static void main(String[] args){
        int[] arr = {2,6,7,4,3};
        System.out.println(Arrays.toString(Ex(arr)));

    }
    static int[] Ex(int[] arr){
        for(int i=0; i<arr.length-1; i++){
            for(int j=1; j<arr.length-i; j++){
                if(arr[j]<arr[j-1]){
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                }
            }
        }
        return arr;
    } 
    static boolean IsSorted(int[] arr){
        boolean b = true;
        for(int i=0; i<arr.length-1; i++){
           if(arr[i]>arr[i+1]){
            b = false;
            break;
           }
        }
        return b;
    }

}