// 742. Second Highest Occurring Element
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class secondMostFrequentElement{
    public static int secondMostFrequentElement(int[] nums){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int num : nums)  map.put(num, map.getOrDefault(num, 0) + 1);
        int max = Collections.max(map.values());
        int min = Integer.MAX_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for(int key : map.keySet()){
            if(map.get(key) != max) secondMax = Math.max(secondMax, map.get(key));
        }
        for(int key : map.keySet()){
            if(map.get(key) == secondMax) min = Math.min(min, key);
        }
        return min == Integer.MAX_VALUE ? -1 : min;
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
        int result = secondMostFrequentElement(nums);
        System.out.println(result);
    }
}