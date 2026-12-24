// Minimum and Maximum in BST
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findMinMax{
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val = val;
        }
    }
    public static int[] findMinmax(TreeNode root){
        if(root == null) return new int[]{};
        TreeNode curr = root;
        while(curr.left != null){
            curr = curr.left;
        }
        int min = curr.val;
        curr = root;
        while(curr.right != null){
            curr = curr.right;
        }
        int max = curr.val;
        return new int[]{min, max};
    }
    public static void main(String[] args){
        TreeNode root = new TreeNode(8);
        root.left = new TreeNode(3);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(6);
        root.right = new TreeNode(12);
        root.right.left = new TreeNode(10);
        root.right.right = new TreeNode(14);
        int[] result = findMinmax(root);
        System.out.println(Arrays.toString(result));
    }
}