public class Queue {
    Node front;
    Node rear;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    public int peek() {
        return front.data;
    }

    public void enqueue(int data) {
        Node newNode = new Node(data);
        if (front == null && rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public int dequeue() {
        if (front == null && rear == null) {
            System.out.println("Queue is empty!!!");
            return -1;
        }
        int data = front.data;
        front = front.next;
        return data;
    }

    public void display() {
        if (front == null && rear == null) {
            System.out.println("Queue is empty!!!");
            return;
        }
        Node temp = front;
        while (temp != null) {
            System.out.print(temp.data);
            if(temp.next!=null)
                System.out.print(" -- ");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        for (int i = 0; i <= 5; i++) {
            q.enqueue(i);
        }
        q.display();
        System.out.println("\n" + q.dequeue());
        q.display();
    }
}
