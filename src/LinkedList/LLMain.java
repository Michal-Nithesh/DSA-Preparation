package LinkedList;

public class LLMain {
    static void main(String[] args) {
        SLL list = new SLL();
        list.insertFirst(10);
        list.insertFirst(12);
        list.insertFirst(14);

        list.insertLast(20);

        list.insert(32, 3);
        list.display();
        list.size();
//        list.delete(14);
        list.find(20);

        list.insertRec(20, 2);
        list.display();

//        DLL doublyLL = new DLL();
//        doublyLL.insertFirst(10);
//        doublyLL.insertFirst(12);
//        doublyLL.insertFirst(14);
//        doublyLL.insertFirst(16);
////        doublyLL.display();
//        doublyLL.insertLast(20);
//        doublyLL.insert(16, 18);
//        doublyLL.display();

//        CLL circularLL = new CLL();
//        circularLL.insert(12);
//        circularLL.insert(14);
//        circularLL.insert(16);
//        circularLL.insert(18);
//        circularLL.display();
//        circularLL.delete(14);
//        circularLL.display();
    }
}
