// 241. Kth element of 2 sorted arrays
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class kthElement{
    public static int kthElement(int[] nums1, int[] nums2, int k){
        int idx1 = 0; int idx2 = 0;
        while(idx1 < nums1.length && idx2 < nums2.length){
            int smallest;
            if(nums1[idx1] <= nums2[idx2]){
                smallest = nums1[idx1];
                idx1++;
            }
            else {
                smallest = nums2[idx2];
                idx2++;
            }
            k--;
            if(k == 0) return smallest;
        }
        while(idx2 < nums2.length){
            k--;
            if(k == 0) return nums2[idx2];
            idx2++;
        }
        while(idx1 < nums1.length){
            k--;
            if(k == 0) return nums1[idx1];
            idx1++;
        }
        return -1;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n1 = scan.nextInt();
        System.out.println("Enter the Arrays 1 : ");
        int[] nums1 = new int[n1];
        for(int i = 0;i < nums1.length; i++){
            nums1[i] = scan.nextInt();
        }
        System.out.println("Enter the Size : ");
        int n2 = scan.nextInt();
        System.out.println("Enter the Arrays 2 : ");
        int[] nums2 = new int[n2];
        for(int i = 0;i < nums2.length; i++){
            nums2[i] = scan.nextInt();
        }
        System.out.println("Enter the K : ");
        int k = scan.nextInt();
        int result = kthElement(nums1, nums2, k);
        System.out.println(result);
    }
}