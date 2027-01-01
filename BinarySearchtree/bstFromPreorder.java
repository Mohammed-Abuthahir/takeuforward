// 173. Construct a BST from a preorder traversal
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class bstFromPreorder{
    static class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val = val;
        }
    }
    public static TreeNode insert(TreeNode root, int num){
        if(root == null) return new TreeNode(num);
        if(num < root.val) root.left = insert(root.left, num);
        else root.right = insert(root.right, num);
        return root;
    }
    public static TreeNode bstfrompreorder(int[] preorder){
        TreeNode root = null;
        for(int num : preorder){
            root = insert(root, num);
        }
        return root;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] preorder = new int[n];
        for(int i = 0;i < preorder.length; i++){
            preorder[i] = scan.nextInt();
        }
        TreeNode result = bstfrompreorder(preorder);
        inorder(result);
    }
    public static void inorder(TreeNode root){
        if(root == null) return;
        inorder(root.left);
        System.out.println(root.val);
        inorder(root.right);
    }

}