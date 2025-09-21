public class LinkedList {
    Node head;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    void AddFirst(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }
        newnode.next = head;
        head = newnode;
    }

    void AddLast(int data) {
        Node newnode = new Node(data);
        if (head == null) {
            head = newnode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newnode;
    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " --> ");
            temp = temp.next;
        }
        System.out.println("Null");
    }

    Node reverseLL() {
        Node next = null, prev = null, curr = head;
        while (curr != null) {
            next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    void RemoveFirst() {
        if (head == null)
            return;
        head = head.next;
    }

    void RemoveLast() {
        if (head == null)
            return;
        Node temp = head;
        if (temp.next == null) {
            head = null;
        }
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    boolean search(int x) {
        Node temp = head;
        while (temp != null) {
            if (temp.data == x)
                return true;
            temp = temp.next;
        }
        return false;
    }

    void insertAfterNode(int data, int before) {
        Node newNode = new Node(data);
        if (head == null) {
            return;
        }
        Node temp = head;
        while (temp != null) {
            if (temp.data == before) {
                break;
            }
            temp = temp.next;
        }
        if (temp != null) {
            newNode.next = temp.next;
            temp.next = newNode;
        } else {
            System.out.println("Value doesn't exist");
        }
    }

    void insertAtIndex(int data, int n) {
        if (head == null) {
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        int i = 0;
        while (temp.next != null) {
            i++;
            if (i == n) {
                break;
            }
            temp = temp.next;
        }
        if (i < n) {
            System.out.println("Index out of bounds error");
            return;
        }
        Node newNode = new Node(data);
        if (temp.next != null) {
            newNode.next = temp.next;
            temp.next = newNode;
        }
    }

    public void deleteThisValue(int value) {
        if (head == null) {
            System.out.println("LL is empty!!!");
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            if(temp.next!=null){
                if (temp.next.data == value) {
                    temp.next = temp.next.next;
                    break;
                }
            }
            temp = temp.next;
        }
    }

    public void deleteByIndex(int n){
        if(head == null){
            System.out.println("LL is empty");
            return;
        }
        Node temp = head;
        int i=0;
        while(temp.next!=null){
            i++;
            if(i==n){
                break;
            }
            temp = temp.next;
        }
        if(i<n){
            System.out.println("Index out of bounds error");
            return;
        }
        if(temp.next!=null){
            temp.next = temp.next.next;
        }
    }

    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        for (int i = 0; i <= 5; i++) {
            ll.AddFirst(i);
        }
        for (int i = 6; i <= 10; i++) {
            ll.AddLast(i);
        }
        ll.display();
        ll.head = ll.reverseLL();
        ll.display();
        ll.RemoveFirst();
        ll.display();
        ll.RemoveLast();
        ll.display();
        System.out.println(ll.search(8));
        ll.insertAfterNode(50, 60);
        ll.display();
        ll.insertAtIndex(15, 3);
        ll.display();
        ll.deleteThisValue(8);
        ll.display();
        ll.deleteByIndex(5);
        ll.display();
    }
}