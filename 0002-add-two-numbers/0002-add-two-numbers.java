/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode d = new ListNode(-1);
        ListNode ptr=d;
        ListNode a=l1,b=l2;
        int carry=0;
        while(a!=null && b!=null){
            int nodeVal=a.val+b.val+carry;
            ListNode newNode=new ListNode(nodeVal%10);
            ptr.next=newNode;
            ptr=ptr.next;
            a=a.next;
            b=b.next;
            carry=nodeVal/10;
        }
        while(a!=null){
            int nodeVal=a.val+carry;
            ListNode newNode=new ListNode(nodeVal%10);
            ptr.next=newNode;
            ptr=ptr.next;
            a=a.next;
            carry=nodeVal/10;
        }
        while(b!=null){
            int nodeVal=b.val+carry;
            ListNode newNode=new ListNode(nodeVal%10);
            ptr.next=newNode;
            ptr=ptr.next;
            b=b.next;
            carry=nodeVal/10;
        }
        if(carry!=0){
            ListNode newNode=new ListNode(carry);
            ptr.next=newNode;
            ptr=ptr.next;
        }
        ptr.next=null;
        return d.next;
    }
}