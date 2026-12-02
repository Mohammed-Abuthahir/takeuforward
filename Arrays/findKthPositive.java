// 367. Kth Missing Positive Number
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findKthPositive{
    public static int kthMissing(int[] nums, int k){
        int idx = 0;
        for(int i = 1;i < Integer.MAX_VALUE; i++){
            if(idx < nums.length && nums[idx] == i){
                idx++;
            }
            else k--;
            if(k == 0) return i;
        }
        return -1;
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
        System.out.println("Enter the K ");
        int k = scan.nextInt();
        int result = kthMissing(nums, k);
        System.out.println(result);
    }
}