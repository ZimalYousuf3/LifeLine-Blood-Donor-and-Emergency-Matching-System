package structures;

import model.Request;

public class MinHeap {
    HeapNode head;
    int size;

    public boolean isEmpty() {
        return size == 0;
    }

    HeapNode getNode(int index) {
        HeapNode temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;
    }

    boolean isBefore(Request a, Request b) {
        if (a.urgency != b.urgency) {
            return a.urgency < b.urgency;
        }
        return a.id < b.id;
    }

    void swap(HeapNode a, HeapNode b) {
        Request t = a.req;
        a.req = b.req;
        b.req = t;
    }

    public void insert(Request r) {
        HeapNode n = new HeapNode(r);
        if (head == null) {
            head = n;
        } else {
            getNode(size - 1).next = n;
        }
        size++;
        heapifyUp(size - 1);
    }

    void heapifyUp(int i) {
        if (i == 0) {
            return;
        }
        int parent = (i - 1) / 2;
        HeapNode child = getNode(i);
        HeapNode par = getNode(parent);

        if (isBefore(child.req, par.req)) {
            swap(child, par);
            heapifyUp(parent);
        }
    }

    public Request peek() {
        if (head == null) {
            System.out.println("Heap is empty");
            return null;
        }
        return head.req;
    }

    public Request extractMin() {
        if (head == null) {
            System.out.println("Heap is empty");
            return null;
        }
        Request top = head.req;

        if (size == 1) {
            head = null;
            size = 0;
            return top;
        }

        HeapNode last = getNode(size - 1);
        head.req = last.req;
        getNode(size - 2).next = null;
        size--;

        heapifyDown(0);
        return top;
    }

    void heapifyDown(int i) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int smallest = i;

        if (left < size && isBefore(getNode(left).req, getNode(smallest).req)) {
            smallest = left;
        }
        if (right < size && isBefore(getNode(right).req, getNode(smallest).req)) {
            smallest = right;
        }

        if (smallest != i) {
            swap(getNode(i), getNode(smallest));
            heapifyDown(smallest);
        }
    }

    public void display() {
        HeapNode temp = head;
        while (temp != null) {
            System.out.print("(" + temp.req.patient + ", urgency " + temp.req.urgency + ") -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public int getSize() {
        return size;
    }
}