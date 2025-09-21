public class Stack1 {
    Node top;

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    void push(int data) {
        Node newNode = new Node(data);
        if (top == null) {
            top = newNode;
            return;
        }
        newNode.next = top;
        top = newNode;
    }

    int peek() {
        return top.data;
    }

    int pop() {
        if (top == null) {
            System.out.println("Stack is empty!!!");
            return -1;
        }
        int data = top.data;
        top = top.next;
        return data;
    }

    void display(){
        if(top==null){
            return;
        }
        Node temp = top; 
        while(temp!=null){
            System.out.println(temp.data);
            if(temp.next!=null)
                System.out.println("|");
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        Stack1 st = new Stack1();
        for (int i = 1; i <= 5; i++) {
            st.push(i);
        }
        st.display();
        System.out.println(st.pop());
        System.out.println(st.peek());
    }
}
