// 836. Print all primes till N
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class primeTillN{
    public static boolean prime(int n){
            if(n <= 1) return false;
            for(int i = 2; i * i <= n; i++){
                if(n % i == 0){
                    return false;
                }
            }
            return true;
        }
     public static ArrayList<Integer> primeTillN(int n) {
            ArrayList<Integer> nums = new ArrayList<>();
            for(int i = 1;i <= n; i++){
                if(prime(i)){
                    nums.add(i);
                }
            }
            return nums;
        }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the N : ");
        int n = scan.nextInt();
        ArrayList<Integer> result = primeTillN(n);
        System.out.println(result);
    }
}