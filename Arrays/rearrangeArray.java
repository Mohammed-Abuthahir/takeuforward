// 375. Rearrange array elements by sign
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class rearrangeArray{
    public static int[] rearrange(int[] nums){
        int[] temp = new int[nums.length];
        int index = 0;
        for (int num : nums) {
            if (num > 0) temp[index++] = num;
        }
        for (int num : nums) {
            if (num <= 0) temp[index++] = num;
        }
        int idx = 0;
        int left = 0; int right = nums.length - 1;
        int mid = left + (right - left + 1) / 2;
        while(left <= mid && mid <= right){
            nums[idx++] = temp[left++];
            nums[idx++] = temp[mid++];
        }
        return nums;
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
        int[] result = rearrange(nums);
        System.out.println(Arrays.toString(result));
    }
}