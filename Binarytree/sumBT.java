// Sum of Binary Tree
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class sumBT{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static int sumBT(Node root){
        if(root == null) return 0;
        return root.data + sumBT(root.left) + sumBT(root.right);
    }
    public static void main(String[] args){
        Node root = new Node(15);
        root.left = new Node(10);
        root.left.left = new Node(8);
        root.left.right = new Node(12);
        root.right = new Node(20);
        root.right.left = new Node(16);
        root.right.right = new Node(25);
        int result = sumBT(root);
        System.out.println(result);
    }
}