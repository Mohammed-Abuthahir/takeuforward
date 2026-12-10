// 695. Second Largest Element
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class secondLargestElement{
    public static int secondLargest(int[] nums){
        int max = 0; int secondMax = 0;
        for(int num : nums) max = Math.max(max, num);
        for(int num : nums) {
            if(max != num) secondMax = Math.max(secondMax, num);
        }
        return secondMax;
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
        int result = secondLargest(nums);
        System.out.println("Second Largest ELement : "+result);
    }
}