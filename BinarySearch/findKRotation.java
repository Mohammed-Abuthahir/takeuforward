// 765. Find out how many times the array is rotated
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findKRotation{
    public static int findKRotation(int[] nums){
        int left = 0;
        int right = nums.length - 1;
        while(left < right){
            int mid = left + (right - left) / 2;
            if(nums[mid] > nums[right]){
                left = mid + 1;
            }
            else right = mid - 1;
        }
        return left;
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
        int result = findKRotation(nums);
        System.out.println(result);
    }
}