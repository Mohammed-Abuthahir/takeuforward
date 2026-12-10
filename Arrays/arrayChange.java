// 2295. Replace Elements in an Array
import java.util.*;
import java.util.Arrays;
import java.util.Scanner;
class arrayChange{
    public static int[] arrayChange(int[] nums, int[][] arr){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = arr.length - 1; i >= 0; i--){
            map.put(arr[i][0], map.getOrDefault(arr[i][1], arr[i][1]));
        }
        for(int i = 0;i < nums.length; i++){
            nums[i] = map.getOrDefault(nums[i], nums[i]);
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
        System.out.println("Enter the Matrix : ");
        int[][] arr = new int[3][2];
        for(int i = 0;i < arr.length; i++){
            for(int j = 0;j < arr[i].length; j++){
                arr[i][j] = scan.nextInt();
            }
        }
        int[] result = arrayChange(nums, arr);
        System.out.println(Arrays.toString(result));
    }
}