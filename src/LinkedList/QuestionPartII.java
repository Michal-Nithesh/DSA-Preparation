package LinkedList;

import LinkedList.QuestionPartI.ListNode;

import java.util.List;

public class QuestionPartII {
    // Code => 148
    // Important: If it asks node as return type, you always return head
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }
        ListNode midElement = getMid(head);
        ListNode left = sortList(head);
        ListNode right = sortList(midElement);

        return merge(left, right);
    }
    private ListNode merge(ListNode list1, ListNode list2){
        ListNode dummyHead = new ListNode();
        ListNode tail = dummyHead;
        while (list1 != null && list2 != null){
            if(list1.val < list2.val){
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
    private ListNode getMid(ListNode head){
        ListNode midPrev = null; // Kinda slow pointer && head is a fast pointer
        while(head != null && head.next != null){
            if(midPrev == null){
                midPrev = head;
            } else {
                midPrev = midPrev.next;
            }
            head = head.next.next;
        }
        ListNode mid = midPrev.next;
        midPrev.next = null;
        return mid;
    }


    // Linked List variables
    private int size;
    private ListNode head;
    private ListNode tail;

    public void bubbleSort() {
        if (size <= 1) {
            return;
        }
        bubbleSort(size - 1, 0);
    }
    public void bubbleSort(int row, int col){
        if(row == 0){
            return;
        }
        if(col < row){
            ListNode first = get(col);
            ListNode second = get(col + 1);
            if(first.val > second.val){
                // Swap
                if(first == head){
                    head = second;
                    first.next = second.next;
                    second.next = first;
                } else if (second == tail){
                    ListNode prev = get(col - 1);
                    prev.next = second;
                    tail = first;
                    first.next = null;
                    second.next = tail;
                } else {
                    ListNode prev = get(col - 1);
                    prev.next = second;
                    first.next = second.next;
                    second.next = first;
                }
            }
            bubbleSort(row, col + 1);
        } else {
            bubbleSort(row - 1, col);
        }
    }
    public ListNode get(int index){
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }
        ListNode node = head;
        for(int i = 0; i < index; i++){
            node = node.next;
        }
        return node;
    }

    // Code => 206
    // Reverse the LinkedList using Recursion
    // This will take more space, it was using Stack
    private void reverseRecursion(ListNode node){
        if(node == tail){
            head = tail;
            return;
        }

        reverseRecursion(node.next);
        tail.next = node;
        tail = node;
        tail.next = null;
    }
    public void reverseIter(){
        if(size < 2){
            return;
        }

        // Three pointers
        ListNode prev = null;
        ListNode present = head;
        ListNode next = present.next;

        while(present != null){
            present.next = prev;
            prev = present;
            present = next;
            if(next != null) {
                next = next.next;
            }
        }
        head = prev; // At the end previous will be the last node
    }

    public ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode present = head;

        while(present != null){
            ListNode next = present.next;
            present.next = prev;
            prev = present;
            present = next;
        }
        return prev;
    }

    // Code => 92
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if(left == right){ // Edge case
            return head;
        }
        // Three pointers
        ListNode current = head; // Starts from head
        ListNode prev = null;

        for (int i = 0; current != null && i < left - 1; i++) {
            prev = current;
            current = current.next;
        }
        ListNode last = prev;
        ListNode newEnd = current;

        ListNode next = current.next;
        // Reverse btw left and right
        for (int i = 0; current != null && i < right - left + 1; i++) {
            current.next = prev;
            prev = current;
            current = next;
            if(next != null) {
                next = next.next;
            }
        }
        if(last != null){
            last.next = prev;
        } else {
            head = prev;
        }
        newEnd.next = current;
        return head;
    }

    // Code => 234
    public boolean isPalindrome(ListNode head) {
        ListNode mid = QuestionPartI.ListNode.middleNode(head);
        ListNode revSecHalf = reverseList(mid); // This will be the second half's head
        ListNode tempHead = revSecHalf; // For re-reverse

        // Compare both halves
        while(head != null && revSecHalf != null){
            if(head.val != revSecHalf.val){
                break; // Why we not return means we have to re-reverse
            }
            head = head.next;
            revSecHalf = revSecHalf.next;
        }

        reverseList(tempHead); // Here happens re-reverse

        return head == null || revSecHalf == null;
    }

    // Code => 143
    public void reorderList(ListNode head) {
        if(head == null || head.next == null){
            return;
        }

        ListNode mid = ListNode.middleNode(head);

        ListNode headSecond = reverseList(mid);
        ListNode headFirst = head;

        // Re-arrange
        while(headFirst != null && headSecond != null){
            ListNode temp = headFirst.next;
            headFirst.next = headSecond;
            headFirst = temp;

            temp = headSecond.next;
            headSecond.next = headFirst;
            headSecond = temp;
        }

        // Next of tail to null
        if(headFirst != null){
            headFirst.next = null;
        }
    }
}
