// Digit Sum - II
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class digitSum{
    public static int digitSum(int N){
        int sum = 0;
        while(N > 0){
            int digit = N % 10;
            sum = sum + digit;
            N = N / 10;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the N : ");
        int N = scan.nextInt();
        int result = digitSum(N);
        System.out.println(result);
    }
}