package algorithms;

import model.Donor;

public class Sorting {

    // ---------- BUBBLE SORT BY ID ----------
    public static void bubbleSortById(Donor[] d, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (d[j].id > d[j + 1].id) {
                    Donor temp = d[j];
                    d[j] = d[j + 1];
                    d[j + 1] = temp;
                }
            }
        }
    }

    // ---------- MERGE SORT BY NAME ----------
    public static void mergeSortByName(Donor[] d, int left, int right) {
        if (left >= right) {
            return;
        }
        int mid = (left + right) / 2;
        mergeSortByName(d, left, mid);
        mergeSortByName(d, mid + 1, right);
        merge(d, left, mid, right);
    }

    static void merge(Donor[] d, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;
        Donor[] L = new Donor[n1];
        Donor[] R = new Donor[n2];

        for (int a = 0; a < n1; a++) {
            L[a] = d[left + a];
        }
        for (int b = 0; b < n2; b++) {
            R[b] = d[mid + 1 + b];
        }

        int i = 0;
        int j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (L[i].name.compareToIgnoreCase(R[j].name) <= 0) {
                d[k] = L[i];
                i++;
            } else {
                d[k] = R[j];
                j++;
            }
            k++;
        }
        while (i < n1) {
            d[k] = L[i];
            i++;
            k++;
        }
        while (j < n2) {
            d[k] = R[j];
            j++;
            k++;
        }
    }

    // ---------- QUICK SORT BY DISTANCE ----------
    public static void quickSortByDistance(Donor[] d, int low, int high) {
        if (low < high) {
            int p = partition(d, low, high);
            quickSortByDistance(d, low, p - 1);
            quickSortByDistance(d, p + 1, high);
        }
    }

    static int partition(Donor[] d, int low, int high) {
        int pivot = d[high].distance;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (d[j].distance <= pivot) {
                i++;
                Donor t = d[i];
                d[i] = d[j];
                d[j] = t;
            }
        }
        Donor t2 = d[i + 1];
        d[i + 1] = d[high];
        d[high] = t2;
        return i + 1;
    }
}