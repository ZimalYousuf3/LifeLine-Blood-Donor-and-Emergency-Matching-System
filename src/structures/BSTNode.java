package structures;

import model.Request;

public class BSTNode {
    int id;
    Request req;
    BSTNode left;
    BSTNode right;

    public BSTNode(Request req) {
        this.id = req.id;
        this.req = req;
        this.left = null;
        this.right = null;
    }
}