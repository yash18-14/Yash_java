import java.util.*;
public class leetcodeRecursion{
    public static void main(String[] args){        
    // int[] arr1 = {1,2,2,1};
    // int[] arr2 = {2,2};
    // String str = "Yash";
    // reve(str);
    //     System.out.println(find(arr1,arr2));
    // String s = "the sky is blue";
        
        System.out.println(Arrays.toString(getNoZeroIntegers(19)));
            

    }
    static int leet509(int n){
        if(n==0){
            return 0;               
        }
        else if(n==1){
            return 1;
        }
        return leet509(n-1) +leet509(n-2);
    }
    static void num(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        num(n-1);
    }
    static void numrev(int n){
        if(n==0){
            return;
        }
        numrev(n-1);
        System.out.println(n);
    }
    static void numboth(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        numboth(n-1);
        System.out.println(n);
        
    }
    static boolean leet9(int n){
        int start = 0;
        int end = (int) Math.log10(n);
        boolean b = false;
        while(start<end){
            if(start == end){
                start ++;
                end--;
                b = true;
            }
            else{
                b = false;
            }
        }
        return b;
    }
    // static int count(int n){
    //     return helper(n, 0);
    // } 
    // private static int helper(int n,int c){
    //     if(n==0){
    //         return c;
    //     }
    //     int rem = n%10;
    //     if(rem == 0){
    //         return helper(n/10, c+1);
    //     }
        
    //     return helper(n/10,c);
    // }
    static int leet1342(int n){
        return helper(n,0);
    }
    private static int helper(int n,int c){
        if(n==0){
            return c;
        }
        if(n%2==0){
            return helper(n/2, c+1);
        }  
        return helper(n-1, c+1);
    }
    static boolean isSorted(int[] arr, int index){
        if(index == arr.length-1){
            return true;
        }
        return arr[index] < arr[index+1] && isSorted(arr, index+1);
    }
    static int linear(int[] arr, int target,int index){
        if(index == arr.length){
            return -1;
        }
        if(arr[index] == target){
            return index;
        }
        return linear(arr,target,index+1);
    }

    static ArrayList<Integer> list = new ArrayList<>();
    static void linear1(int[] arr,int target,int index){
        if(index == arr.length){
            return;
        }
        if(arr[index] == target){
            list.add(index);
        }
        linear1(arr,target,index+1);
    }    
    static ArrayList<Integer> find(int[] arr, int target, int index, ArrayList<Integer> l){
        if(index == arr.length){
            return l;
        }
        if(arr[index] == target){
            l.add(index);
        }
        return find(arr,target,index+1,l);
    }
    static boolean leet231(int n){
        if(n==1){
            return true;
        }
        if(n<=0){
            return false;
        }
        if(n%2 != 0){
            return false;
        }
        return leet231(n/2);
    } 
    static boolean leet326(int n){
        if(n==1){
            return true;
        }
        if(n<=0){
            return false;
        }
        if(n%3 != 0){
            return false;
        }
        return leet326(n/3);
    }
    static void leet344(char[] s,int left,int right){
        if(left>=right){
            return;
        }

        char temp = s[left];
        s[left] = s[right];
        s[right] = temp;
            
        leet344(s, left+1,right-1);     
    }
    static int leet27(int[] nums, int val){
        int k = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] != val){
                nums[k] = nums[i];
                k = k+1;
            }
        }    
        return k;    
    }
    static int[] leet66(int[] digits){
        for(int i=digits.length-1; i>=0; i--){
            if(digits[i]<9){
                digits[i]++;
                return digits;
            }
            digits[i] = 0;
        }
        int[] result = new int[digits.length+1];
        result[0] = 1;
        return result;
        
    }
    static int gfg(int[] arr){
        int FirsHighest = -1;
        int SecondHighest = -1;   
        for(int i = 0; i<arr.length; i++){
            if(arr[i]>FirsHighest){
                SecondHighest = FirsHighest;
                FirsHighest = arr[i]; 
            }
            else if(arr[i]<FirsHighest && arr[i]>SecondHighest){
                SecondHighest = arr[i];
            }
        }
        if(FirsHighest == SecondHighest){
                return -1;
            }
        return SecondHighest;
    }
    static int missingNum(int arr[]){
        int Sum = 0;
        int ExSum = 0;
        int n = arr.length+1;
        for(int i=0; i<arr.length; i++){
            Sum = Sum + arr[i];
        }
        for(int j=1; j<n+1; j++){
            ExSum = ExSum + j;
        }
        int ans = ExSum-Sum;
        return ans;
    }
    static int leet1672(int[][] accounts){
        int maxWealth = 0;
        for(int i=0; i<accounts.length; i++){
            int sum = 0;
            for(int j=0; j<accounts[i].length; j++){
                sum = sum + accounts[i][j];
            }
            if(sum > maxWealth){
                    maxWealth = sum;
                }
        }
        
        return maxWealth;
    }
    static List<String> leet412(int n){
        List<String> l = new ArrayList<>();
        for(int i=1; i<=n; i++){
            if(i%3==0 && i%5==0){
                l.add("FizzBuzz");
            }
            else if(i%3==0){
                l.add("Fizz");
            }
            else if(i%5==0){
                l.add("Buzz");
            }
            else{
                l.add(String.valueOf(i));
            }
        }
        return l;
    }
    static int leet485(int[] nums){
        int max = 0 ;
        int count = 0;
        for(int i=0; i<nums.length; i++){
            if(nums[i] == 1){
                count++;
            }
            if(count>max){
                    max = count;
                }
           if(nums[i] == 0){
                count = 0;
            }
        }
        return max;
    }
    static void leet283(int[] nums){
        int i = 0;
        for(int j=0; j<nums.length; j++){
            if(nums[j] != 0){
                nums[i] = nums[j];
                i++;
            }
        }
        while(i<nums.length){
            nums[i] = 0;
            i++;
        }
    }
    static int leet136(int[] nums){
        int ans = 0;
        for(int i=0; i<nums.length; i++){
            ans = nums[i] ^ ans;
        }
        return ans;
    }
    static boolean leet217(int[] nums){
       HashSet<Integer> set = new HashSet<>();
       for(int i=0; i<nums.length; i++){
        if(!set.contains(nums[i])){  
            set.add(nums[i]);         
        }
        else{
            return true;
        }
       }
       return false;
    }
    static List<Integer> leet442(int[] nums){
        HashSet<Integer> set = new HashSet<>();      
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            if(!set.contains((nums[i]))){
                set.add(nums[i]);
            }
            else{
                list.add(nums[i]);
            }
        } 
        return list;
    }
    static int leet80(int[] nums){
        int i = 2;
        for(int j=2; j<nums.length; j++){
            if(nums[j]!=nums[i-2]){
                nums[i] = nums[j];
                i++;
            }
        }
        return i;
    }
    static void leet189(int[] nums, int k){
        k = k%nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k);
        reverse(nums,k,nums.length-1);
    }
    static int[] reverse(int[] nums,int start,int end){
        while(start<end){
            int temp = nums[start];
            nums[start] = nums[end];
            nums[end] = temp;
            start++;
            end--;
        }
        return nums;
    }
    static String revString(String s){
        char[] arr = s.toCharArray();
        int left = 0;
        int right = s.length()-1;
        while(left<right){
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
        return new String(arr);
    }
    // static String leet5(String s){
        
    //     for(int i=0; i<s.length(); i++){
            
    //     }
        
    // } 
    static int leet414(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<nums.length; i++){
            set.add(nums[i]);
        }
        ArrayList<Integer> list = new ArrayList<>(set);
        Collections.sort(list,Collections.reverseOrder());
        if(list.size()<3){
            return list.get(0);
        }
        return list.get(2);  
    }
    static int leet560(int[] nums, int k){
       int count = 0;
        for(int i=0; i<nums.length; i++){
            int sum = 0;
            for(int j=i; j<nums.length; j++){
                sum = sum + nums[j];
                if(sum==k){
                    count++;
                }
            }
        }
        return count;
    }
    static int leet169(int[] nums){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i], map.getOrDefault(nums[i], 0)+1);
        }
        for(int key: map.keySet()){
            if(map.get(key)>nums.length/2){
                return key;
            }
        }
        return 0;
    }
    static int leet11(int[] height){
        int left = 0;
        int right = height.length-1;
        int MaxWater =  0;
        while(left <= right){
            int width = right - left;
            int h = Math.min(height[left], height[right]);
            int area = width * h;
            if(MaxWater < area){
                MaxWater = area;
            }
            if(height[left] < height[right]){
            left++;
            }
            else{
                right--;
            }
        }
        return MaxWater;
    }
    static void leet75(int[] nums){
        int low = 0;
        int  mid = 0;
        int high = nums.length-1;
        while(mid<=high){
            if(nums[mid]==0){
                int temp = nums[mid];
                nums[mid] = nums[low];
                nums[low] = temp;
                low++;
                mid++;
            }
            else if(nums[mid]==1){
                mid++;
            }
            else if(nums[mid]==2){
                int temp = nums[mid];
                nums[mid] = nums[high];
                nums[high] = temp;
                high--;
            }
        }
    }
    static int leet28(String h, String n) {
        if (n.length() == 0) {
            return 0;
        }
        for (int i = 0; i <= h.length() - n.length(); i++) {
            int j;
            for (j = 0; j < n.length(); j++) {
                if (h.charAt(i + j) != n.charAt(j)) {
                    break;
                }
            }
            if (j == n.length()) {
                return i;
            }
        }
        return -1;
    }
    static int leet215(int[] nums, int k){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<nums.length; i++){
            list.add(nums[i]);
        }
        Collections.sort(list);
        int ans = list.size()-k;
        return list.get(ans);
    }
    static int[] leet349(int[] nums1, int[] nums2){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<nums1.length; i++){
            for(int j=0; j<nums2.length; j++){
                if(nums1[i]==nums2[j] && !list.contains(nums1[i]) ){
                    list.add(nums2[j]);
                }
            }
        }
        int[] nums3 = new int[list.size()];
        int index = 0;
        for(int i=0; i<list.size(); i++){
            nums3[index] = list.get(i);
            index++;
        }
        return nums3;
    }
    static int[] leet347(int[] nums,int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            map.put(nums[i],map.getOrDefault(nums[i], 0)+1);
        }   
        int[] arr = new int[map.size()];
        int idx = 0;
        for(int key: map.keySet()){
            arr[idx] = key;
            idx++;
        }
        for(int i=0; i<arr.length; i++){
        for(int j=i+1; j<arr.length; j++){
            if(map.get(arr[i]) < map.get(arr[j])){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
    }
        int[] arr1 = new int[k];
        for(int i=0; i<k; i++){
            arr1[i] = arr[i];
        }
        return arr1;
    }
    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        ArrayList<Integer> ans = new ArrayList<>();
        int start = 0;
        int sum = 0;
        for(int end=0; end<arr.length; end++){
            sum = sum +arr[end];
            while(sum>target){
                sum = sum-arr[start];
                start++;
            }
            if(sum==target){
                ans.add(start+1);
                ans.add(end+1);
                return ans;
            }
        }
        ans.add(-1);
        return ans;
    }
    static ArrayList<Integer> findDuplicates(int[] arr){
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr.length; i++){
            if(!set.contains(arr[i])){
                set.add(arr[i]);
            }
            else{
                ans.add(arr[i]);   
            }
        }
        return ans;
    }
    static String leet451(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0)+1);
        }
        ArrayList<Character> list = new ArrayList<>();
        for(char ch: map.keySet()){
            list.add(ch);
        }
        for(int i=0; i<list.size(); i++){
            for(int j=i+1; j<list.size(); j++){
                if(map.get(list.get(i)) < map.get(list.get(j))){
                    char temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch: list){
            for(int i=0; i<map.get(ch); i++){
                sb.append(ch);
            }
        }
        return sb.toString();
    }
    static boolean leet242(String s, String t){
        ArrayList<Character> list1 = new ArrayList<>();
        ArrayList<Character> list2 = new ArrayList<>();
        for(int i=0; i<s.length(); i++){
            list1.add(s.charAt(i));
        }
        for(int i=0; i<t.length(); i++){
            list2.add(t.charAt(i));
        }
        Collections.sort(list1);
        Collections.sort(list2);
        if(list1.size()==list2.size()){
            for(int i=0; i<list1.size(); i++){
                if(list1.get(i)!=list2.get(i)){
                    return false;
                }
            }
        }
        else if(list1.size()!=list2.size()){
            return false;
        }
        return true;
    }
    static List<List<Integer>> leet15(int[] nums) {
    List<List<Integer>> ans = new ArrayList<>();
    ArrayList<Integer> list = new ArrayList<>();
    for (int num : nums) {
        list.add(num);
    }
    Collections.sort(list);
    int n = list.size();

    for (int i = 0; i < n - 2; i++) {
        if (i > 0 && list.get(i).equals(list.get(i - 1))) {
            continue;
        }
        int left = i + 1;
        int right = n - 1;
        while (left < right) {

            int sum = list.get(i) + list.get(left) + list.get(right);
            if (sum == 0) {
                List<Integer> triplet = new ArrayList<>();
                triplet.add(list.get(i));
                triplet.add(list.get(left));
                triplet.add(list.get(right));
                ans.add(triplet);
                left++;
                right--;
                while (left < right && list.get(left).equals(list.get(left - 1))) {
                    left++;
                }
                while (left < right && list.get(right).equals(list.get(right + 1))) {
                    right--;
                }
            } 
            else if (sum < 0) {
                left++;
            } 
            else {
                right--;
            }
        }
    }
    return ans;
    }
    static int leet58(String s){
        int count = 0;
        int i = s.length()-1;
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        while(i>=0 && s.charAt(i)!=' '){
            count++;
            i--;
        }
        return count;
    }
    static int leet387(String s){
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0; i<s.length(); i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i), 0)+1);
        }
        for(int i=0; i<s.length(); i++){
            if(map.get(s.charAt(i))==1){
                return i;
            }
        }
        return -1;
    }
    static void merge(int[] nums1, int m, int[] nums2, int n){
        int i = m-1;
        int j = n-1;
        int k = nums1.length-1;
        while(j>=0){
            if(i >= 0 && nums1[i] > nums2[j]){
                nums1[k] = nums1[i];
                i--;
                k--;
            }
            else {
                nums1[k] = nums2[j];
                j--;
                k--;
            }
        }
    }
    static void rotate(int[][] matrix) {
        for(int i=0; i<matrix.length; i++){
            for(int j=i+1; j<matrix.length; j++){
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        for(int i=0; i<matrix.length; i++){
            int left = 0;
            int right = matrix.length-1;
            while(left < right){
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }
    }
    static boolean leet219(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i])) {
                int prevIndex = map.get(nums[i]);   
                if (i - prevIndex <= k) {          
                    return true;
                }
            }
            map.put(nums[i], i);
        }
        
        return false;
    }
    static ArrayList<Integer> leaders(int[] arr){
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0; i<arr.length; i++){
            int right = i+1;
            int max = arr[i+1];
            while(right <arr.length){
                if(arr[i] > max){
                    max = arr[i];
                    right++;
                }
            }
            if(max == max){
                list.add(max);
            }
        }
        return list;
    }
    static int kthSmallest(int[] arr, int k){
        ArrayList<Integer> list = new ArrayList<>();
        for(int num: arr){
            list.add(num);
        }
        Collections.sort(list);
        return list.get(k-1);
    }
    static boolean isPalindrome(String s){
        String str = s.replaceAll("[^a-zA-Z0-9]", "");
        String str1 = str.toLowerCase();
        int left = 0;
        int right = str1.length()-1;
        while(left<right){
            if(str1.charAt(left)!=str1.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
    static int threeSumClosest(int[] nums, int target){
        Arrays.sort(nums);
        int closer = nums[0] + nums[1] + nums[2];
        for (int i = 0; i < nums.length; i++) {
            int left = i + 1;
            int right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (Math.abs(sum - target) < Math.abs(closer - target)) {
                    closer = sum;
                }
                if (sum == target) {
                    return sum;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return closer;
    }
    static boolean isHappy(int n) {
        HashSet<Integer> seen = new HashSet<>();
        while (n != 1 && !seen.contains(n)) {
            seen.add(n);
            n = getNextNumber(n); 
        }
        return n == 1;
    }
    static int getNextNumber(int n) {
        int sum = 0;
        while (n > 0) {
            int digit = n % 10;
            sum += digit * digit;
            n = n / 10;
        }
        return sum;
    }
    static int leet3(String s){
        int result = 0;
        int left = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        char[] arr = s.toCharArray();
        int right = 0;
        for(; right<arr.length; right++){
            int idx = map.getOrDefault(arr[right], -1);
            if(idx != -1 && idx>=left){
                result = Math.max(result, right - 1 - left + 1);
                left = idx+1;
            }
            map.put(arr[right], right);
        }
        return Math.max(result, right - 1 - left + 1);
    }
    static int countPairs(List<Integer> nums, int target) {
        int ans = 0;
        Collections.sort(nums);
        int left = 0;
        int right = nums.size()-1;
        while(left < right){
            if((nums.get(left) + nums.get(right)) < target){
                ans  = ans + right - left;
                left++;
            }
            else{
                right--;
            }
        }
        return ans;
    }
    static String customSortString(String order, String s){
        StringBuilder sb = new StringBuilder();
        StringBuilder sb1 = new StringBuilder();
        ArrayList<Character> list = new ArrayList<>();
        HashSet<Character> set = new HashSet<>();
        for(char i: s.toCharArray()){
            list.add(i);
        }
        for(char i: order.toCharArray()){
            set.add(i);
        }
        for(char i: s.toCharArray()){
            if(set.contains(i)){
                sb.append(i);
            }
            else{
                sb1.append(i);
            }
        }
        for(int i=0; i<sb1.length(); i++){
            sb.append(i);
        }
        return sb.toString();
    }
    static void pattern(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }  
    static int leet424(String s, int k){
        int count=0, left=0,maxlength=0;
        for(int right=0; right<s.length();right++){
            if(s.charAt(right)=='A'){
                count++;
            }
            while(count>k){
                if(s.charAt(right)=='A'){
                    count--;
                }
                left++;
            }
            maxlength = Math.max(maxlength, right-left+1);
        }
        return maxlength;  
    } 
    static boolean find(int[]a,int[]b){
        HashSet<Integer> set = new HashSet<>();
        for(int num: a){
            set.add(num);
        }
        for(int num: b){
            if(!set.contains(b[num]));
            return false;
        }
        return true;
    }
    static int findMiddleFromStack(Deque<Integer> st){
        int size = st.size();
        int count = 0;
        while(count != size/2){
            st.pop();
            count++;
        }
        return st.peek();
    }
    static int[] getNoZeroIntegers(int n) {
        int[] ans = new int[2];
        for(int i=1; i<n-1; i++){
            int j = n-i;
            if((i+j) == n && !String.valueOf(i).contains("0") && !String.valueOf(j).contains("0")){
                ans[0] = i;
                ans[1] = j;
                break;
            }

        }
        return ans;
    }
    static boolean isLongPressedName(String name, String typed){
        int i = 0;
        int j = 0;

        while(j < typed.length()) {

            if(i < name.length() && name.charAt(i) == typed.charAt(j)) {
                i++;
                j++;
            }
            else {
                j++;
            }
        }

        return i == name.length();
    }
    static int longestUniqueSubstr(String s) {
        ArrayList<Character> list = new ArrayList<>();
        char[] arr = s.toCharArray();
        int max = 0;
        int currMax = 0;
        for(int i=0; i<arr.length-1; i++){
            if(!list.contains(arr[i])){
                list.add(arr[i]);
                currMax = currMax+list.size();
            }
            else{
                list.clear();
                if(currMax>max){
                    max = currMax;
                }
                currMax = 0;
            }
        }
        return max;
        
    }
    static boolean isValid(String s){
        Stack<Character> st = new Stack<>();
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == '(' || s.charAt(i) == '{' || s.charAt(i) == '['){
                st.push(s.charAt(i));
            }
            else if(s.charAt(i) == ')' && st.peek() == '('){
                st.pop();
            }
            else if(s.charAt(i) == '}' && st.peek() == '{'){
                st.pop();
            }
            else if(s.charAt(i) == ']' && st.peek() == '['){
                st.pop();
            }
            
        }
        if(!st.isEmpty()){
            return false;
        }
        return true;
    }
    static String removeStars(String s) {
        Deque<Character> st = new ArrayDeque<>();
        StringBuilder ans = new StringBuilder();
        for(char ch: s.toCharArray()){
            if(ch != '*'){
                st.push(ch);
            }
            else if(ch == '*'){
                if(!st.isEmpty()){
                    st.pop();
                }
            }
        }
        if(!st.isEmpty()){
            while(!st.isEmpty()){
                ans.append(st.pop());
            }
        }

        return ans.reverse().toString();
    }
    static int[] dailyTemperatures(int[] temperatures) {
        int[] ans = new int[temperatures.length];
        for(int i=0; i<temperatures.length; i++){
            for(int j=i+1 ; j<temperatures.length; j++){
                if(temperatures[j]>temperatures[i]){
                    ans[i] = j-i;
                    break;
                }
                else{
                    ans[i] = 0;
                }
            }
        }
        return ans;
    }
    static int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int[] ans = new int [nums1.length];
        for(int i=0; i<nums1.length; i++){
            ans[i] = -1;
            for(int j=0; j<nums2.length; j++){
                if(nums1[i] == nums2[j]){
                    for(int k = j+1; k<nums2.length; k++){
                        if(nums2[k]>nums1[i]){
                            ans[i] = nums2[k];
                            break;
                        }
                    }
                }
            }
        }
        return ans;
    }
    
}                       