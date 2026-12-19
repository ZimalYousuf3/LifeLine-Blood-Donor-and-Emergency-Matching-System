package structures;

import model.Donor;

public class HashTable {
    HashNode[] table;
    int m;
    int count;
    public int collisions;

    public HashTable(int m) {
        this.m = m;
        table = new HashNode[m];
        count = 0;
        collisions = 0;
    }

    int hash(String phone) {
        long number = Long.parseLong(phone);
        return (int) (number % m);
    }

    void place(HashNode n) {
        int index = hash(n.donor.phone);

        if (table[index] == null) {
            table[index] = n;
        } else {
            collisions++;
            HashNode temp = table[index];
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = n;
        }
    }

    public void insert(Donor d) {
        if (search(d.phone) != null) {
            System.out.println("Phone " + d.phone + " already exists");
            return;
        }
        place(new HashNode(d));
        count++;

        if ((double) count / m > 1) {
            rehash();
        }
    }

    public Donor search(String phone) {
        HashNode temp = table[hash(phone)];
        while (temp != null) {
            if (temp.donor.phone.equals(phone)) {
                return temp.donor;
            }
            temp = temp.next;
        }
        return null;
    }

    public void delete(String phone) {
        int index = hash(phone);
        HashNode temp = table[index];
        HashNode prev = null;

        while (temp != null) {
            if (temp.donor.phone.equals(phone)) {
                if (prev == null) {
                    table[index] = temp.next;
                } else {
                    prev.next = temp.next;
                }
                count--;
                return;
            }
            prev = temp;
            temp = temp.next;
        }
        System.out.println("Phone " + phone + " not found");
    }

    boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    void rehash() {
        HashNode[] old = table;
        int oldSize = m;

        m = 2 * m + 1;
        while (!isPrime(m)) {
            m++;
        }
        table = new HashNode[m];
        collisions = 0;

        for (int i = 0; i < oldSize; i++) {
            HashNode temp = old[i];
            while (temp != null) {
                HashNode nextNode = temp.next;
                temp.next = null;
                place(temp);
                temp = nextNode;
            }
        }
        System.out.println("Table grew to size " + m);
    }

    public void display() {
        for (int i = 0; i < m; i++) {
            System.out.print(i + " : ");
            HashNode temp = table[i];
            while (temp != null) {
                System.out.print("(" + temp.donor.phone + ", " + temp.donor.name + ") -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
        System.out.println("Donors: " + count + ", table size: " + m + ", collisions: " + collisions);
    }
}