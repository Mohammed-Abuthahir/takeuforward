// 769. Length of loop in LL
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findLengthOfLoop{
    static class ListNode{
        int val;
        ListNode next;
        ListNode(int val){
            this.val = val;
        }
    }
    public static int countLength(ListNode Meetingpoint){
        ListNode curr = Meetingpoint;
        int length = 0;
        do {
            curr = curr.next;
            length++;
        } while (curr != Meetingpoint);

        return length;
    }
    public static int findLengthofLoop(ListNode head){
        ListNode fast = head;
        ListNode slow = head;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if(fast == slow){
                return countLength(slow);
            }
        }
        return 0;
    }
    public static void main(String[] args){
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = head.next;
        int result = findLengthofLoop(head);
        System.out.println(result);
    }
}