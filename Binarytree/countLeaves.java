// Count Leaves in Binary Tree
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class countLeaves{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static int countLeaves(Node root){
        if(root == null) return 0;
        if(root.left == null && root.right == null) return 1;
        return countLeaves(root.left) + countLeaves(root.right);
    }
    public static void main(String[] args){
        Node root = new Node(4);
        root.left = new Node(8);
        root.left.left = new Node(7);
        root.left.left.left = new Node(3);
        root.right = new Node(10);
        root.right.left = new Node(5);
        root.right.right = new Node(1);
        int result = countLeaves(root);
        System.out.println(result);
    }
}