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
    public int getDecimalValue(ListNode head) {
        if(head.next==null && head.val==0) return 0;
        if(head.next==null && head.val==1) return 1;
        ListNode temp=head;
        int cnt=0;
        while(temp!=null){
            cnt++;
            temp=temp.next;
        }
        ListNode left=head;
        int ans=0;
        while(cnt>0){
            ans+=left.val*Math.pow(2,cnt-1);
            cnt--;
            left=left.next;
        }
        return ans;
    }
}