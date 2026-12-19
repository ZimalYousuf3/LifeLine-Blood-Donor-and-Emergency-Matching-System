package structures;
import model.Donor;

public class AVLTree {
    AVLNode root;

    // ---------- HEIGHT AND BALANCE ----------
    int height(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return node.height;
    }

    void updateHeight(AVLNode node) {
        int l = height(node.left);
        int r = height(node.right);
        if (l > r) {
            node.height = l + 1;
        } else {
            node.height = r + 1;
        }
    }

    int getBalance(AVLNode node) {
        if (node == null) {
            return 0;
        }
        return height(node.left) - height(node.right);
    }

    public int getHeight() {
        return height(root);
    }

    // ---------- ROTATIONS ----------
    AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);
        return x;
    }

    AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);
        return y;
    }

    AVLNode balance(AVLNode node) {
        updateHeight(node);
        int bf = getBalance(node);

        if (bf > 1 && getBalance(node.left) >= 0) {
            return rotateRight(node);
        }
        if (bf > 1 && getBalance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bf < -1 && getBalance(node.right) <= 0) {
            return rotateLeft(node);
        }
        if (bf < -1 && getBalance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    // ---------- INSERT ----------
    public void insert(Donor d) {
        root = insertNode(root, d);
    }

    AVLNode insertNode(AVLNode node, Donor d) {
        if (node == null) {
            return new AVLNode(d);
        }
        if (d.id < node.id) {
            node.left = insertNode(node.left, d);
        } else if (d.id > node.id) {
            node.right = insertNode(node.right, d);
        } else {
            System.out.println("ID " + d.id + " already exists");
            return node;
        }
        return balance(node);
    }

    // ---------- SEARCH ----------
    public Donor search(int id) {
        AVLNode temp = root;
        while (temp != null) {
            if (id == temp.id) {
                return temp.donor;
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

    AVLNode deleteNode(AVLNode node, int id) {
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
            AVLNode small = findMin(node.right);
            node.id = small.id;
            node.donor = small.donor;
            node.right = deleteNode(node.right, small.id);
        }
        return balance(node);
    }

    AVLNode findMin(AVLNode node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }

    // ---------- TRAVERSALS ----------
    public void inorder() {
        inorderNode(root);
    }

    void inorderNode(AVLNode node) {
        if (node == null) return;
        inorderNode(node.left);
        System.out.print(node.id + " ");
        inorderNode(node.right);
    }

    public void preorder() {
        preorderNode(root);
    }

    void preorderNode(AVLNode node) {
        if (node == null) return;
        System.out.print(node.id + " ");
        preorderNode(node.left);
        preorderNode(node.right);
    }

        public int toArray(Donor[] arr) {
        return fill(root, arr, 0);
    }

    int fill(AVLNode node, Donor[] arr, int index) {
        if (node == null) {
            return index;
        }
        index = fill(node.left, arr, index);
        arr[index] = node.donor;
        index++;
        index = fill(node.right, arr, index);
        return index;
    }
}