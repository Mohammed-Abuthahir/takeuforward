import java.util.Arrays;
import java.util.Scanner;

class MergeBuffer {
    public static void mergeSorted(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1;
        int p2 = n - 1;
        int p = m + n - 1;

        while (p1 >= 0 && p2 >= 0) {
            if (nums1[p1] > nums2[p2]) {
                nums1[p] = nums1[p1];
                p1--;
            } else {
                nums1[p] = nums2[p2];
                p2--;
            }
            p--;
        }

        while (p2 >= 0) {
            nums1[p] = nums2[p2];
            p2--;
            p--;
        }
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter valid count m in nums1: ");
        int m = scan.nextInt();

        System.out.print("Enter length n of nums2: ");
        int n = scan.nextInt();

        // nums1 needs total capacity m + n (first m valid, last n buffer)
        int[] nums1 = new int[m + n];
        System.out.println("Enter " + m + " sorted elements for nums1:");
        for (int i = 0; i < m; i++) {
            nums1[i] = scan.nextInt();
        }

        int[] nums2 = new int[n];
        System.out.println("Enter " + n + " sorted elements for nums2:");
        for (int i = 0; i < n; i++) {
            nums2[i] = scan.nextInt();
        }

        mergeSorted(nums1, m, nums2, n);
        System.out.println("Merged array: " + Arrays.toString(nums1));

        scan.close();
    }
}