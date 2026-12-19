package structures;

import model.Donor;

public class AVLNode {
    int id;
    Donor donor;
    int height;
    AVLNode left;
    AVLNode right;

    public AVLNode(Donor donor) {
        this.id = donor.id;
        this.donor = donor;
        this.height = 1;
        this.left = null;
        this.right = null;
    }
}
