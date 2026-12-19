package structures;

public class MyStack {
    ListNode top;

    public boolean isEmpty() {
        return top == null;
    }

    public void push(String data) {

        ListNode n = new ListNode(data);
        n.next = top;
        top = n;
    }

    public String pop() {

        if (top == null) {
            System.out.println("Stack is empty");
            return null;
        }

        String value = top.data;
        top = top.next;
        return value;
    }

    public String peek() {

        if (top == null) {
            System.out.println("Stack is empty");
            return null;
        }

        return top.data;
    }

    public void display() {

        ListNode temp = top;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }
}