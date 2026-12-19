package structures;

public class MyLinkedList {
    ListNode head;

    public boolean isEmpty() {

        return head == null;
    }

    public void insertFront(String data) {

        ListNode n = new ListNode(data);

        if (head == null) {
            head = n;
            return; 
        }

        n.next = head;
        head = n;
    }

    public void insertBack(String data) {

        ListNode n = new ListNode(data);

        if (head == null) {
            head = n;
            return;
        }

        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = n;
    }

    public void deleteFront() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        head = head.next;
    }

    public void deleteBack() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head.next == null) {
            head = null;
            return;
        }

        ListNode temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public boolean search(String key) {

        ListNode temp = head;

        while (temp != null) {

            if (temp.data.equals(key)) {
                return true;
            }
            temp = temp.next;
        }
        return false;
    }

    public void display() {

        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public String toText() {
        String result = "";
        ListNode temp = head;
        while (temp != null) {
            result = result + temp.data;
            if (temp.next != null) {
                result = result + ", ";
            }
            temp = temp.next;
        }
        return result;
    }
}