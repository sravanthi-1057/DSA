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
    public ListNode merge(ListNode h1, ListNode h2){
        ListNode d=new ListNode(-1);
        ListNode t=d;
        while(h1!=null && h2!=null){
            if(h1.val<h2.val){
                d.next=h1;
                h1=h1.next;
                d=d.next;
            }
            else{
                d.next=h2;
                h2=h2.next;
                d=d.next;
            }
        }
        if(h1==null)
            d.next=h2;
        else
            d.next=h1;
    return t.next;
    }
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        return merge(list1,list2);
    }
}