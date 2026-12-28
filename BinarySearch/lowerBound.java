// 729. Lower Bound
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class lowerBound{
    public static int lowerbound(int[] nums, int x){
        int left = 0;
        int right = nums.length - 1;
        int min = Integer.MAX_VALUE;
        while(left <= right){
            int mid = left + (right - left) / 2;
           if (nums[mid] >= x) {
                min = mid;
                right = mid - 1; 
            } else {
                left = mid + 1;  
            }
         }
         return min == Integer.MAX_VALUE ? nums.length : min;
    }
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] nums = new int[n];
        for(int i = 0;i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        System.out.println("Enter the X : ");
        int x = scan.nextInt();
        int result = lowerbound(nums, x);
        System.out.println(result);
    }
}
