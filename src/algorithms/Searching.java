package algorithms;

import model.Donor;

public class Searching {

    public static int linearSearchByName(Donor[] d, int n, String name) {
        for (int i = 0; i < n; i++) {
            if (d[i].name.equalsIgnoreCase(name)) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearchById(Donor[] d, int n, int id) {
        int low = 0;
        int high = n - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (d[mid].id == id) {
                return mid;
            } else if (d[mid].id < id) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }
}