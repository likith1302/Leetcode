import java.util.*;

class Solution {
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();

        while (head != null) {
            ListNode temp = head;
            int val = temp.val;
            int m = 0;

            while (temp != null) {
                if (val < temp.val) {
                    m = temp.val;
                    break;
                }
                temp = temp.next;
            }

            head = head.next;
            arr.add(m);
        }

        int[] ans = new int[arr.size()];

        for (int i = 0; i < arr.size(); i++) {
            ans[i] = arr.get(i);
        }

        return ans;
    }
}