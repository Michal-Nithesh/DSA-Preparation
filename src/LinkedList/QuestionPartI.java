
package LinkedList;

public class QuestionPartI {

    public static class ListNode {
        int val;
        int size;
        ListNode next;
        ListNode tail;
        ListNode() {
            this.size = 0;
        }
        ListNode(int val) {
            this.val = val;
        }
        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }

        // LeetCode 83: Remove Duplicates from Sorted List
        public ListNode deleteDuplicates(ListNode head) {
            ListNode node = head;
            while (node != null && node.next != null) {
                if (node.val == node.next.val) {
                    node.next = node.next.next;
                } else {
                    node = node.next;
                }
            }
            return head;
        }

        // LeetCode 21: Merge Two Sorted Lists
        public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
            ListNode dummyHead = new ListNode();
            ListNode tail = dummyHead;
            while (list1 != null && list2 != null) {
                if (list1.val < list2.val) {
                    tail.next = list1;
                    list1 = list1.next;
                    tail = tail.next;
                } else {
                    tail.next = list2;
                    list2 = list2.next;
                    tail = tail.next;
                }
            }
            tail.next = (list1 != null) ? list1 : list2;
            return dummyHead.next;
        }

        // Here comes Fast & Slow pointer
        // Code => 141
        public boolean hasCycle(ListNode head) {
            ListNode fast = head;
            ListNode slow = head;
            while(fast != null && fast.next != null){
                fast = fast.next.next;
                slow = slow.next;
                if(fast == slow){
                    return true;
                }
            }
            return false;
        }
        public int lengthCycle(ListNode head) {
            ListNode fast = head;
            ListNode slow = head;
            while(fast != null && fast.next != null){
                fast = fast.next.next;
                slow = slow.next;
                if(fast == slow){
                    ListNode temp = slow;
                    int length = 0;
                    do {
                        temp = temp.next;
                        length++;
                    } while(temp != slow);
                    return length;
                }
            }
            return 0;
        }
        // Code => 142
        public ListNode detectCycle(ListNode head) {
            int length = 0;
            ListNode fast = head;
            ListNode slow = head;

            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
                if(slow == fast){
                    length = lengthCycle(slow);
                    break;
                }
            }

            if(length == 0){
                return null;
            }

            // Find the start
            ListNode fisrt = head;
            ListNode second = head;
            while(length > 0){
                second = second.next;
                length--;
            }
            // Keep moving both forward and they will meet at cycle start
            while(fisrt != second){
                fisrt = fisrt.next;
                second = second.next;
            }
            return second;
        }
        // Code => 202
        public boolean isHappy(int n) {
            int slow = n;
            int fast = n;
            do {
                slow = findSquare(slow);
                fast = findSquare(findSquare(fast));
            } while (slow != fast);

            return slow == 1;
        }
        private int findSquare(int num){
            int ans = 0;
            while(num > 0){
                int lastDigit = num % 10;
                ans += lastDigit * lastDigit;
                num /= 10;
            }
            return ans;
        }
        // Code => 876
        public static ListNode middleNode(ListNode head) {
            ListNode fast = head;
            ListNode slow = head;
            while(fast != null && fast.next != null){
                slow = slow.next;
                fast = fast.next.next;
            }
            return slow;
        }
    }

    // Display function for List format
    public void displayLL(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Insert Node
    public ListNode insert(ListNode head, int value) {
        ListNode newNode = new ListNode(value);
        if (head == null) {
            return newNode;
        }
        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return head;
    }
}
