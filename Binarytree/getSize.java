// Size of Binary Tree
import java.util.*;
class getSize{
    static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static int getSize(Node root){
        if(root == null) return 0;
        return 1 + getSize(root.left) + getSize(root.right);
    }
    public static void main(String[] args){
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        int result = getSize(root);
        System.out.println(result);
    }
}
