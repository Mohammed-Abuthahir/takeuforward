// 945. Pascal's Triangle III
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class pascalTriangleIII{
    public static List<List<Integer>> pascalTriangleIII(int n) {
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0;i < n; i++){
            List<Integer> ans =  new ArrayList<>();
            for(int j = 0;j <= i; j++){
                if(j == 0 || j == i) ans.add(1);
                else ans.add(res.get(i - 1).get(j - 1) + res.get(i - 1).get(j));
            }
            res.add(ans);
        }
        return res;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the N : ");
        int n = scan.nextInt();
        List<List<Integer>> result = pascalTriangleIII(n);
        System.out.println(result);
    }
}