// 361. Insert a given node in BST
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class insertIntoBST{
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val = val;
        }
    }
    public static TreeNode insertintoBST(TreeNode root, int val){
        if(root == null) return new TreeNode(val);
        if(val < root.val){
            root.left = insertintoBST(root.left, val);
        }
        else if(val > root.val){
            root.right = insertintoBST(root.right, val);
        }
        return root;
    }
    public static void main(String[] args){
        TreeNode root = new TreeNode(4);
        root.left = new TreeNode(2);
        root.right = new TreeNode(7);
        root.left.left = new TreeNode(1);
        root.left.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        int val = 5;
        TreeNode result = insertintoBST(root, val);
        inorder(result);
    }
    public static void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        System.out.print(root.val + " ");
        inorder(root.right);
    }
}