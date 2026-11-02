package LinkedList;

public class LL {

    private Node head;
    private Node tail;

    private int size;
    public LL(){
        this.size = size;
    }
    private class Node {
        private int data;
        private Node next;

        public Node(int data){
            this.data = data;
        }

        public Node(int data, Node next){
            this.data = data;
            this.next = next;
        }
    }
}
