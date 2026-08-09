public class Practice{
    public static void main(String[] args){
        int[] arr = {10,69,56,69,52};
        // OneDarr(arr);
        // System.out.println("The sum of the given array is: " + sum(arr));
        // System.out.println("The max element of the given array is: " + MaxElement(arr));
        // System.out.println("The minimum element of the given array is: " + MinElement(arr));
        // // System.out.println("Total Even numbers in an arrayis: " + CountEven(arr));
        // System.out.println("Total Odd numbers in an array  is: " + CountOdd(arr));
        // Reverse(arr);
        // System.out.println(Arrays.toString(arr));
        // System.out.println(frequency(arr,1));
        // int result = LinearSearch(arr, 10);
        // if(result != -1){
        //     System.out.println("Element found at index: " +result);
        // }
        // else{
        //     System.out.println("Element not found!");
        // }
        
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
    public static void Reverse(int[] arr){
        int temp;
        int start = 0;
        int end = arr.length-1;
        while(start < end){
            temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        
    }
    public static int frequency(int[] arr, int num){
        int freq = 0;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == num){
                freq = freq + 1;
            }
        }
        return freq;
    }
    public static int LinearSearch(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i] == target){
                return i;
            }
        }
        return -1;
    }
    
}