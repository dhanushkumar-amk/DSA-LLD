
package COLLEGE_PLACEMENT.LINKEDLIST;

public class Inro {

    public static void main(String[] args) {
        Node list = new Node();

        list.insertFirst(10);
        list.insertFirst(20);
        list.insertFirst(30);

        list.insertLast(100);

        list.display();
    }
}

class Node {
    Node next;
    int val;

    Node head = null;

    public Node() {
    }

    public Node(Node next, int val) {
        this.next = next;
        this.val = val;
    }

    public Node(int val) {
        this.val = val;
    }

    public void insertFirst(int val) {
        Node newNode = new Node(val);

        newNode.next = head;
        head = newNode;
    }


    public void insertLast(int val){
        if (head == null)
            insertFirst(val);

        Node temp = head;

        while(temp.next != null){
            temp = temp.next;
        }

        Node newNode = new Node(val);

        temp.next = newNode;
        newNode.next = null;

    }

    public void display() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}
