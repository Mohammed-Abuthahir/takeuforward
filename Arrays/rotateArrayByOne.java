// 832. Left Rotate Array by One
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class rotateArrayByOne{
    public static void rotateArrayByOne(int[] nums){
        int first = nums[0];
        for(int i = 1;i < nums.length; i++){
            nums[i - 1] = nums[i];
        }
        nums[nums.length - 1] = first;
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
        rotateArrayByOne(nums);
        System.out.println(Arrays.toString(nums));
    }
}