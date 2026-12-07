// 335. Convert a Number to Hexadecimal
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class toHex{
    public static String toHex(int num){
        return Integer.toHexString(num);
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Num : ");
        int num = scan.nextInt();
        String result = toHex(num);
        System.out.println(result);
    }
}