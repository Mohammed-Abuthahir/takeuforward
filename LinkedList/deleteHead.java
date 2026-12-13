
// 901. Deletion of the head of LL
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class deleteHead{
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }
    public static ListNode deleteHead(ListNode head){
        if(head == null || head.next == null) return null;
        return head.next;
    }
    public static void main(String[] args){
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        ListNode result = deleteHead(head);
        display(head);
    }
    public static void display(ListNode head){
        ListNode curr = head;
        while(curr != null){
            System.out.println(curr.val + "->");
            curr = curr.next;
        }
    }
}