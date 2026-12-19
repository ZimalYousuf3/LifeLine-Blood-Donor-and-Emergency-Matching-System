package model;

import structures.*;

public class DataStore {
    public AVLTree donors;
    public HashTable phones;
    public BST requests;
    public MinHeap critical;
    public MyQueue normal;
    public MyStack undo;
    public Graph city;
    public MyLinkedList hospitals;
    public Hospital[] hospitalList;
    public Request lastServed;

    public DataStore() {
        donors = new AVLTree();
        phones = new HashTable(11);
        requests = new BST();
        critical = new MinHeap();
        normal = new MyQueue();
        undo = new MyStack();
        hospitals = new MyLinkedList();
        hospitalList = new Hospital[2];

        buildCity();

        hospitals.insertBack("Holy Family Hospital");
        hospitals.insertBack("Benazir Bhutto Hospital");
        hospitalList[0] = new Hospital(1, "Holy Family Hospital", 4);
        hospitalList[1] = new Hospital(2, "Benazir Bhutto Hospital", 5);
    }

    void buildCity() {
        city = new Graph(6);
        city.setName(0, "Saddar");
        city.setName(1, "Chaklala");
        city.setName(2, "Satellite Town");
        city.setName(3, "Committee Chowk");
        city.setName(4, "Holy Family Hospital");
        city.setName(5, "Benazir Bhutto Hospital");

        city.addEdge(0, 1, 4);
        city.addEdge(0, 2, 2);
        city.addEdge(1, 3, 5);
        city.addEdge(2, 3, 8);
        city.addEdge(3, 4, 2);
        city.addEdge(3, 5, 6);
        city.addEdge(4, 5, 3);
    }

    public boolean addDonor(Donor d) {
        if (donors.search(d.id) != null) {
            return false;
        }
        if (phones.search(d.phone) != null) {
            return false;
        }
        donors.insert(d);
        phones.insert(d);
        undo.push("DONOR " + d.id);
        return true;
    }

    public boolean recordDonation(int donorId, String date) {
        Donor d = donors.search(donorId);
        if (d == null) {
            return false;
        }
        d.history.insertBack(date);
        return true;
    }

    public boolean addRequest(Request r) {
        if (requests.search(r.id) != null) {
            return false;
        }
        requests.insert(r);
        if (r.urgency <= 2) {
            critical.insert(r);
        } else {
            normal.enqueue("" + r.id);
        }
        undo.push("REQUEST " + r.id);
        return true;
    }

    public Request serveNext() {
        Request r = null;
        if (!critical.isEmpty()) {
            r = critical.extractMin();
        } else if (!normal.isEmpty()) {
            String idText = normal.dequeue();
            r = requests.search(Integer.parseInt(idText));
        }
        if (r != null) {
            r.served = true;
            lastServed = r;
        }
        return r;
    }

    public String undoLast() {
        String action = undo.pop();
        if (action == null) {
            return "Nothing to undo";
        }
        if (action.startsWith("DONOR ")) {
            int id = Integer.parseInt(action.substring(6));
            Donor d = donors.search(id);
            if (d != null) {
                phones.delete(d.phone);
                donors.delete(id);
            }
            return "Undone: donor " + id + " removed";
        }
        int id = Integer.parseInt(action.substring(8));
        requests.delete(id);
        cleanWaiting();
        return "Undone: request " + id + " removed";
    }

    public boolean deleteDonor(int id) {
        Donor d = donors.search(id);
        if (d == null) {
            return false;
        }
        phones.delete(d.phone);
        donors.delete(id);
        return true;
    }

    void cleanWaiting() {
        MinHeap newHeap = new MinHeap();
        while (!critical.isEmpty()) {
            Request r = critical.extractMin();
            if (requests.search(r.id) != null) {
                newHeap.insert(r);
            }
        }
        critical = newHeap;

        MyQueue newQueue = new MyQueue();
        while (!normal.isEmpty()) {
            String idText = normal.dequeue();
            if (requests.search(Integer.parseInt(idText)) != null) {
                newQueue.enqueue(idText);
            }
        }
        normal = newQueue;
    }

    public void cancelRequest(int id) {
        requests.delete(id);
        cleanWaiting();
    }

}