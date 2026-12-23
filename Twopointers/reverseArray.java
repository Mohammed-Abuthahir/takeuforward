// Reverse an Array - III
import java.util.*;
import java.util.Arrays;
import java.util.Scanner;
class reverseArray{
    public static void reverseArray(int[] nums){
        int left = 0;
        int right = nums.length - 1;
        while(left <= right){
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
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
        reverseArray(nums);
        System.out.println(Arrays.sort(nums));
    }
}