package LinkedList;

public class DLL {

    private class Node {
        int data;
        Node next;
        Node prev;

        public Node(int data) {
            this.data = data;
        }

        public Node(int data, Node next, Node prev) {
            this.data = data;
            this.next = next;
            this.prev = prev;
        }
    }

    private Node head;

    public void insertFirst(int data){
        Node node = new Node(data);
        node.next = head;
        node.prev = null;
        if(head != null) {
            head.prev = node;
        }
        head = node;
    }
    public void insertLast(int data){
        Node node = new Node(data);
        Node last = head;
        node.next = null;
        if(head == null){
            node.prev = null;
            head = node;
            return;
        }
        while(last.next != null){
            last = last.next;
        }
        last.next = node;
        node.prev = last;
    }
    public void insert(int after, int value){
        Node pre = find(after);

        if(pre == null){
            System.out.println("Node doesn't exist");
            return;
        }
        Node node = new Node(value);
        node.next = pre.next;
        pre.next = node;
        if(node.next != null){
            node.next.prev = node;
        }
    }

    public void display(){
        Node node = head;
        Node last = null;
        while(node != null){
            System.out.print(node.data + " -> ");
            last = node;   // Used for identify the last Node
            node = node.next;
        }
        System.out.println("END");

        System.out.println("Print in Reverse");
        while(last != null){
            System.out.print(last.data + " -> ");
            last = last.prev;
        }
        System.out.println("START");
    }
    public Node find(int value){
        Node node = head;
        while(node != null){
            if(node.data == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }
}
