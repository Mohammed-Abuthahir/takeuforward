// 266. Power Set Bit Manipulation
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class powerSet{
    public static void getAllSubset(HashSet<List<Integer>> result, List<Integer> arr, int[] nums, int idx){
        result.add(new ArrayList<>(arr));
        for(int i = idx; i < nums.length; i++){
            arr.add(nums[i]);
            getAllSubset(result, arr, nums, i + 1);
            arr.remove(arr.size() - 1);
        }
    }
    public static List<List<Integer>> powerSet(int[] nums){
        HashSet<List<Integer>> result = new HashSet<>();
        getAllSubset(result, new ArrayList<>(), nums, 0);
        return new ArrayList<>(result);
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
        List<List<Integer>> result = powerSet(nums);
        System.out.println(result);
    }
}