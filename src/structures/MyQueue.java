package structures;

public class MyQueue {
    ListNode front;
    ListNode rear;
    int count;

    public boolean isEmpty() {
        return front == null;
    }

    public void enqueue(String data) {
        ListNode n = new ListNode(data);
        count++;

        if (rear == null) {
            front = n;
            rear = n;
            return;
        }

        rear.next = n;
        rear = n;
    }

    public String dequeue() {

        if (front == null) {
            System.out.println("Queue is empty");
            return null;
        }

        String value = front.data;
        front = front.next;
        count++;

        if (front == null) {
            rear = null;
        }
        
        return value;
    }

    public String peek() {
        if (front == null) {
            System.out.println("Queue is empty");
            return null;
        }
        return front.data;
    }

    public void display() {
        ListNode temp = front;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public int getCount() {
        return count;
    }
}