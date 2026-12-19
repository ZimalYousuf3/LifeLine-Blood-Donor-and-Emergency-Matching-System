package structures;

public class Node {
    int data;
    int weight;
    Node next;

    public Node(int data, int weight) {
        this.data = data;
        this.weight = weight;
        this.next = null;
    }
}