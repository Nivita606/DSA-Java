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
    public ListNode middleNode(ListNode head) {
        if(head==null) return null;
        if(head.next==null) return head;
        if(head.next.next==null) return head.next;
        int cnt=0;
        ListNode temp=head;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        if(cnt%2==1){
            for(int i = 1 ; i <= cnt/2 ; i++){
                head=head.next;
            }
        }
        else{
            for(int i = 0 ; i < cnt/2 ; i++){
                head=head.next;
            }
        }
        return head;
    }
}