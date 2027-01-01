// 263. Count total nodes in a complete BT or Size of Binary Tree
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class countNodes{
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val = val;
        }
    }
    
    public static int countNode(TreeNode root){
        if(root == null) return 0;
        return 1 + countNode(root.left) + countNode(root.right);
    }
    public static void main(String[] args){
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.left = new TreeNode(6);
        int result = countNode(root);
        System.out.println(result);
    }
}