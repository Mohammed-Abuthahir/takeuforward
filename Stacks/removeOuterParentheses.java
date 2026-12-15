// 420. Remove Outermost Parentheses
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class removeOuterParentheses{
    public static String removeOuterParentheses(String s) {
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        Stack<Character> stack = new Stack<>();
        for(char c : s.toCharArray()){
            sb1.append(c);
            if(c == '(') stack.push(c);
            else if(c == ')') stack.pop();
            if(stack.isEmpty()){
                sb2.append(sb1.toString(), 1, sb1.length() - 1);
                sb1.setLength(0);
            } 
        }
        return sb2.toString();
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the String : ");
        String s1 = scan.next();
        String result = removeOuterParentheses(s1);
        System.out.println(result);
    }
}