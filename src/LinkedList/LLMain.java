package LinkedList;

public class LLMain {
    static void main(String[] args) {
        LL list = new LL();
        list.insertFirst(10);
        list.insertFirst(12);
        list.insertFirst(14);

        list.insertLast(20);

        list.insert(32, 3);
        list.display();
        list.size();
    }
}
