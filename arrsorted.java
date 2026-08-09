public class arrsorted{
    public static void main(String[] args){
        int [] arr = {10,2,3,4,5};
        boolean Issorted = true;
        for(int i=0; i<arr.length-1; i++){
            if(arr[i]>arr[i+1]){
                Issorted = false;
                break; 
            }
        }
        if(Issorted){
            System.out.println("Given array is Sorted");
        }
        else{
            System.out.println("Given array is not sorted");

        }
        

    }
}