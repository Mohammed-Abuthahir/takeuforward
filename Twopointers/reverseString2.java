
// 357. Reverse a String II
import java.util.*;
import java.util.Arrays;
import java.util.Scanner;
class reverseString2{
    public static void reverseString(List<Character> list){
        int left = 0;
        int right = list.size() - 1;
        while(left <= right){
            char temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);
            left++;
            right--;
        }
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        List<Character> list = new ArrayList<>(Arrays.asList('h','e','l','l','o'));
        reverseString(list);
        System.out.println(list);
    }
}