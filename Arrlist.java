import java.util.*;
public class Arrlist{
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(99);
        list.add(14);
        list.add(12);
        list.add(8);
        list.add(10);
        System.out.println(list);
        int[] arr = {10,69,56,4,52};
        // OneDarr(arr);
        // System.out.println("The sum of the given array is: " + sum(arr));
        // System.out.println("The max element of the given array is: " + MaxElement(arr));
        // System.out.println("The minimum element of the given array is: " + MinElement(arr));
        // System.out.println("Total Even numbers in an arrayis: " + CountEven(arr));
        System.out.println("Total Odd numbers in an arrayis: " + CountOdd(arr));
        
    }

    public static void OneDarr(int[] arr){
        for(int i=0; i<arr.length; i++){
            System.out.println(arr[i]);
        }
    }
    public static int sum(int[] arr){
        int sum = 0;
        for(int i=0; i<arr.length; i++){
            sum = sum + arr[i];
        }
        return sum;
    }
    public static int MaxElement(int[] arr){
        int max = arr[0];
        for(int i=1; i<arr.length; i++){
            if(arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }
    public static int MinElement(int[] arr){
        int min = arr[0];
        for(int i=1; i<arr.length; i++){
            if(min>arr[i]){
                min = arr[i];
            }
        }
        return min;
    }
    public static int CountEven(int[] arr){
        int count = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2 == 0){
                count = count + 1;
            }
        }
        return count;
    }
    public static int CountOdd(int[] arr){
        int count = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]%2 != 0){
                count = count + 1;
            }
        }
        return count;
    }
}