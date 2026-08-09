public class leetcodeSearching{
    public static void main(String[] args){
        int[] arr = {3,6,9,15,78,90};
        // System.out.println(leet704(arr,6));
        // System.out.println(Arrays.toString(leet1(arr,5)));
        // System.out.println(leet1346(arr));
        // System.out.println(leet1295(arr));
        System.out.println(leet33(arr,5));
        // System.out.println(leet69(18));
        
    }
    static int leet704(int[] arr, int target){
        for(int i=0; i<arr.length; i++){
            if(arr[i]==target){
                return i;
            }
        }
        return -1;

    }
    static int[] leet1(int[] arr, int target){

        for(int i=0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i]+arr[j]==target){

                    return new int[]{i, j};
                }
            }    
        }
        return new int[]{-1,-1};
    }    
    static boolean leet1346(int[] arr){
            for(int i=0; i<arr.length-1; i++){
                for(int j=i+1; j<arr.length; j++){
                    if(2*arr[i]==arr[j] || arr[i]==2*arr[j]){
                        return true;
                    }
                }
            }
            return false;
    }
    static int leet1295(int[] nums){
        int total = 0;
        for(int i=0; i<nums.length; i++){
            total = total + CalculateEvenOdd(nums[i]);
        }
        return total;
    }

    static int CalculateEvenOdd(int n){
        int count = 0;
        if(FindLength(n)%2 == 0){
            count++;
        }
        return count;
    }
    static int FindLength(int n){
        int len = String.valueOf(n).length();
        return len;
    }
    static int[] leet1365(int[] nums){
        int n = nums.length;
        int[] result = new int[n];
        for(int i=0; i<nums.length; i++){
            int count = 0;
            for(int j=0; j<nums.length; j++){
                if(nums[i]>nums[j]){
                    count = count + 1;
                }
            }
            result[i] = count;
        }
        return result;
    }
    static int[] leet1480(int[] nums){
        int n = nums.length;
        int[] running = new int[n];
        int ans = 0;
        for(int i=0; i<nums.length; i++){
            ans = ans + nums[i];
            running[i] = ans;
        }
        return running; 
    }
    
    static int binarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length-1;
        boolean Isacn = arr[start]<arr[end];
        
        while(start<=end){
            int mid = start + (end-start)/2;
            if(arr[mid]==target){
                return mid;
            }
            if(Isacn){
                if(arr[mid]>target){
                    end = mid-1;
                }else if(arr[mid]<target){
                    start = mid+1;
                }
                else{
                    return mid;
                }
            }
            else if(!Isacn){
                if(arr[mid]>target){
                    start = mid+1;
                }
                else if(arr[mid]<target){
                    end = mid-1;
                }
                else{
                    return mid;
                }
            }
        }
        return -1;
    }
    static int search(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid]>target){
                end = mid-1;
            }
            else if(nums[mid]<target){
                start = mid+1;
            }
            else{
                return mid;
            }
        }
        return -1;
    }
    static int Insertsearch(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid]<target){
                start = mid+1;
            }
            else if(nums[mid]>target){
                end = mid-1;
            }
            else if(nums[mid]==target){
                return mid;
            }
        }
        return start;  
    }
    static boolean isPerfectSquare(int num){
        long s = 1;
        long e = num;
        while(s<=e){
            long mid = s + (e-s)/2;
            if(mid*mid == num){
                return true;
            }
            else if(mid*mid<num){
                s = mid+1;
            }
            else if(mid*mid>num){
                e = mid-1;
            }

        }
        return false;
    }   
    static int leet33(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        
        while(start <= end){
            int mid = start + (end-start)/2;
            if(target == nums[mid]){
                return mid;
            }
            if(nums[start]<=nums[mid]){
                if(target>=nums[start]&&target<nums[mid]){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
            else{
                if(target>nums[mid]&&target<=nums[end]){
                    start = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
         
        }
        return -1;
    }
    static int leet69(int n){
        long start = 1;
        long end = n;
        while(start<=end){
            long mid = start + (end-start)/2;
            if(mid*mid == n){
                return (int)mid;
            }
            else if(mid*mid<n){
                start = mid+1;
            }
            else if(mid*mid>n){
                end = mid-1;
            }
        }
        return (int)end;
    }  
    static int leet26(int nums[]){
        if(nums.length == 0){
            return 0;
        }
        int k = 1;
        for(int i=1; i<nums.length; i++){
            if(nums[i]!=nums[i-1]){
                nums[k] = nums[i];
                k++;
            }
        }    
        return k;
    }  
    static int[] leet34(int[] nums, int target){
        int start = 0;
        int end = nums.length-1;
        int[] result = new int[2];
        result[0] = -1;
        result[1] = -1;
        while(start <= end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                result[0] = mid;
                end = mid-1;
            }
            else if(nums[mid]< target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        } 
        start = 0;
        end = nums.length-1;
        while(start<=end){
            int mid = start + (end-start)/2;
            if(nums[mid] == target){
                result[1] = mid;
                start = mid+1;
            }
            else if(nums[mid]<target){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return result;   
    }
    static int leet268(int[] nums){
        int n = nums.length;
        int exSum = n*(n+1)/2;
        int actSum = 0;
        for(int i=0; i<nums.length; i++){
            actSum = actSum + nums[i];
        }
        return exSum - actSum;
    }
    static int leet121(int[] nums){
        int profit = 0;
        int min = nums[0];
        for(int i=1; i<nums.length; i++){
            if(nums[i]<min){min=nums[i];}
            int Presentprofit = nums[i] - min;
            if(Presentprofit > profit){profit = Presentprofit;}
        
        }
        return profit;
    } 
    static int leet162(int[] nums){
        int start = 0;
        int end = nums.length-1;
        while(start<end){
            int mid = start + (end-start)/2;
            if(nums[mid]<nums[mid+1]){
                start = mid+1;
            }
            if(nums[mid]>nums[mid+1]){
                end = mid;
            }
            
        }
        return start;   
    }
    static int[] searchIn2DArray(int[][] arr, int target){
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j]==target){
                    return new int[] {i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }     
}