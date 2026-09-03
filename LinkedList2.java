public class LinkedList2 {
    public static void main(String[] args) {
        LinkedListImpl ll = new LinkedListImpl();
        ll.insert(2);
        ll.insert(3);
        ll.insert(9);
        ll.insert(0);
        ll.insert(8);

        ll.display();
    }
}

class LinkedListImpl {
    Node head;

    private static class Node {
        int data;
        Node next;

        Node(int value) {
            this.data = value;
            this.next = null;
        }
    }

    public void display() {
        System.out.println("LinkedList:");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    public void insert(int value) {
        Node newNode = new Node(value);
        if (head == null) {
            head = newNode;
        } else if (head.next == null) {
            head.next = newNode;
        } else {
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

    }
}
