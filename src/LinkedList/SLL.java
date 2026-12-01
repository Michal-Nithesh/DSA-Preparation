package LinkedList;

public class SLL {

    private Node head;
    private Node tail;

    private int size;
    public SLL(){
        this.size = 0;
    }

    public void insertFirst(int value){     // O(1)
        Node node = new Node(value);
        node.next = head;
        head = node;

        if(tail == null){
            tail = head;
        }
        size += 1;
    }

    public void insertLast(int value){      // O(1)
        if(tail == null){
            insertFirst(value);
            return;
        }
        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
    }

    public void display(){      // O(n)
        Node temp = head;
        while(temp != null){
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("...END...");
    }

    public void size(){
        System.out.println(size);
    }

    public void insert(int value, int index){       // O(n)
        if(index < 0 || index > size){
            throw new IndexOutOfBoundsException();
        }
        if(index == 0){
            insertFirst(value);
            return;
        }
        if(index == size){
            insertLast(value);
            return;
        }
        Node temp = head;
        for (int i = 1; i < index; i++){
            temp = temp.next;
        }
        Node node = new Node(value, temp.next);
        temp.next = node;
        size++;
    }

    public int deleteFirst(){       // O(1)
        if(head == null){
            throw new IllegalStateException("List is empty");
        }
        int value = head.data;
        head = head.next;
        if(head == null){
            tail = null;
        }
        size--;
        return value;
    }

    public int deleteLast(){        // O(n)
        if(size <= 1) {
            return deleteFirst();
        }
        Node secondLast = get(size - 2);
        int value = tail.data;
        tail = secondLast;
        tail.next = null;
        size--;
        return value;
    }

    public int delete(int index){       // O(n)
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }
        if(index == 0){
            return deleteFirst();
        }
        if(index == size - 1){
            return deleteLast();
        }
        Node prev = get(index - 1);
        int value = prev.next.data;
        prev.next = prev.next.next;
        size--;
        return value;
    }

    public Node get(int index){     // O(n)
        if(index < 0 || index >= size){
            throw new IndexOutOfBoundsException();
        }
        Node node = head;
        for(int i = 0; i < index; i++){
            node = node.next;
        }
        return node;
    }

    public Node find(int value){        // O(n)
        Node node = head;
        while(node != null){
            if(node.data == value){
                return node;
            }
            node = node.next;
        }
        return null;
    }

    // Insert using Recursion
    public void insertRec(int data, int index){     // O(n)
        if(index < 0 || index > size){
            throw new IndexOutOfBoundsException();
        }
        head = insertRec(data, index, head);
        if(index == size - 1) {
            tail = get(size - 1);
        }
    }
    private Node insertRec(int data, int idx, Node node){       // O(n)
        if(idx == 0){
            Node temp = new Node(data, node);
            size++;
            return temp;
        }
        node.next = insertRec(data, idx - 1, node.next);
        return node;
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
