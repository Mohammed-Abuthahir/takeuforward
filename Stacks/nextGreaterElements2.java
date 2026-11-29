// Next Greater Element II
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class nextGreaterElements2{
    public static int[] nextGreater(int[] nums){
         int[] ans = new int[nums.length];
         Arrays.fill(ans, -1);
         int n = nums.length;
         int[] arr = new int[n * 2];
         for(int i = 0;i < arr.length; i++){
             arr[i] = nums[i % n];
         }
         Stack<Integer> stack  = new Stack<>();
         for(int i = 0;i < n; i++){
            while(!stack.isEmpty() && nums[stack.peek()] < arr[i]){
                int idx = stack.pop();
                ans[idx] = arr[i];
            }
            stack.push(i);
         }
         for(int i = n; i < arr.length; i++){
            while(!stack.isEmpty() && nums[stack.peek()] < arr[i]){
                int idx = stack.pop();
                ans[idx] = arr[i];
            }
         }
         return ans; 
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] nums = new int[n];
        for(int i = 0;i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        int[] result = nextGreater(nums);
        System.out.println(Arrays.toString(result));
    }
}