// 839. Count Occurrences in a Sorted Array
import java.util.*;
import java.util.Arrays;
import java.util.Scanner;
class countOccurrences{
    public static int countOccurence(int[] nums , int target){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        return map.getOrDefault(target, -1);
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
        System.out.println("Enter the Target : ");
        int target = scan.nextInt();
        int result = countOccurence(nums, target);
        System.out.println(result);
    }
}