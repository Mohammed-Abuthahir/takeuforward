// 283. Finding Equilibrium Index in an Array
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class equilibriumIndex{
    public static int equilibriumIndex(int[] arr){
        int[] prefix = new int[arr.length];
        prefix[0] = arr[0];
        for(int i = 1;i < prefix.length; i++){
            prefix[i] = prefix[i - 1] + arr[i];
        }
        int[] suffix = new int[arr.length];
        suffix[suffix.length - 1] = arr[arr.length - 1];
        for(int i = suffix.length - 2; i >= 0; i--){
            suffix[i] = suffix[i + 1] + arr[i];
        }
        for(int i = 0;i < prefix.length; i++){
            if(prefix[i] == suffix[i]) return i;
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
        int result = equilibriumIndex(nums);
        System.out.println(result);
    }
}