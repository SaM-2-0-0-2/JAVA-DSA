public class Stack {
    Node top;

    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            next = null;
        }
    }

    public void push(int x){
        Node newNode = new Node(x);
        if(top==null){
            top = newNode;
            return;
        }

        newNode.next = top;
        top = newNode;
    }

    public int pop(){
        int x = top.data;
        top = top.next;
        return x;
    }

    public int peek(){
        return top.data;
    }

    public void display(){
        if(top!=null){
            Node track = top;
            while(track!=null){
                System.out.println(track.data);
                if(track.next!=null)
                    System.out.println("|");
                track = track.next;
            }
        }
    }

    public static void main(String[] args) {
        Stack st = new Stack();
        for (int i = 1; i < 11; i++) {
            st.push(i);
        }
        st.display();
        for (int i = 1; i < 6; i++) {
            System.out.print(st.pop() + " " ); 
        }
        System.out.println(st.peek());
        st.display();
    }
}
