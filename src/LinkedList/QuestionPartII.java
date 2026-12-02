package LinkedList;

public class QuestionPartII {
    public class ListNode {
        int val;
        ListNode next;
        ListNode() {}
        ListNode(int val) {
            this.val = val;
        }
        ListNode(int val, ListNode next) {
            this.val = val; this.next = next;
        }
    }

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
}
