package structures;
import model.Request;

public class BST {
    BSTNode root;

    // ---------- INSERT ----------
    public void insert(Request r) {
        root = insertNode(root, r);
    }

    BSTNode insertNode(BSTNode node, Request r) {
        if (node == null) {
            return new BSTNode(r);
        }
        if (r.id < node.id) {
            node.left = insertNode(node.left, r);
        } else if (r.id > node.id) {
            node.right = insertNode(node.right, r);
        } else {
            System.out.println("ID " + r.id + " already exists");
        }
        return node;
    }

    // ---------- SEARCH ----------
    public Request search(int id) {
        BSTNode temp = root;
        while (temp != null) {
            if (id == temp.id) {
                return temp.req;
            } else if (id < temp.id) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        return null;
    }

    // ---------- DELETE ----------
    public void delete(int id) {
        root = deleteNode(root, id);
    }

    BSTNode deleteNode(BSTNode node, int id) {
        if (node == null) {
            return null;
        }
        if (id < node.id) {
            node.left = deleteNode(node.left, id);
        } else if (id > node.id) {
            node.right = deleteNode(node.right, id);
        } else {
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }
            BSTNode small = findMin(node.right);
            node.id = small.id;
            node.req = small.req;
            node.right = deleteNode(node.right, small.id);
        }
        return node;
    }

    BSTNode findMin(BSTNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // ---------- TRAVERSALS ----------
    public void inorder() {
        inorderNode(root);
    }

    void inorderNode(BSTNode node) {
        if (node == null) return;
        inorderNode(node.left);
        System.out.print(node.id + " ");
        inorderNode(node.right);
    }

    public void preorder() {
        preorderNode(root);
    }

    void preorderNode(BSTNode node) {
        if (node == null) return;
        System.out.print(node.id + " ");
        preorderNode(node.left);
        preorderNode(node.right);
    }

    public void postorder() {
        postorderNode(root);
    }

    void postorderNode(BSTNode node) {
        if (node == null) return;
        postorderNode(node.left);
        postorderNode(node.right);
        System.out.print(node.id + " ");
    }

        public int toArray(Request[] arr) {
        return fill(root, arr, 0);
    }

    int fill(BSTNode node, Request[] arr, int index) {
        if (node == null) {
            return index;
        }
        index = fill(node.left, arr, index);
        arr[index] = node.req;
        index++;
        index = fill(node.right, arr, index);
        return index;
    }
}