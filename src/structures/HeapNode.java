package structures;

import model.Request;

public class HeapNode {
    Request req;
    HeapNode next;

    public HeapNode(Request req) {
        this.req = req;
        this.next = null;
    }
}