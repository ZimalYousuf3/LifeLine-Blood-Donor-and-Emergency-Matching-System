package structures;

import model.Donor;

public class HashNode {
    Donor donor;
    HashNode next;

    public HashNode(Donor donor) {
        this.donor = donor;
        this.next = null;
    }
}