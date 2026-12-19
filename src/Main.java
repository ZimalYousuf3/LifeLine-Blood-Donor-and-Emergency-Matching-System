import gui.MainFrame;
import model.DataStore;
import model.Donor;
import model.Request;

import javax.swing.UIManager;

public class Main {
    static final boolean LOAD_DEMO_DATA = true;

    static void loadDemoData(DataStore store) {
        String hn = "Holy Family Hospital";
        store.addRequest(new Request(101, "Ahmed", "A+", hn, 3));
        store.addRequest(new Request(102, "Bilal", "O-", hn, 1));
        store.addRequest(new Request(103, "Farah", "B+", hn, 4));
        store.addRequest(new Request(104, "Kiran", "A+", hn, 2));

        store.addDonor(new Donor(40, "Hina", "03000000011", "A+", "Saddar", 7));
        store.addDonor(new Donor(10, "Zain", "03000000012", "O-", "Chaklala", 3));
        store.addDonor(new Donor(30, "Ali", "03000000013", "B+", "Committee Chowk", 12));
        store.addDonor(new Donor(20, "Sara", "03000000014", "A+", "Satellite Town", 5));
        store.addDonor(new Donor(50, "Maha", "03000000015", "AB+", "Saddar", 9));
        store.addDonor(new Donor(60, "Amir", "03000000016", "O-", "Satellite Town", 8));
        store.addDonor(new Donor(70, "Noor", "03000000017", "O+", "Committee Chowk", 4));
        store.addDonor(new Donor(80, "Dua", "03000000018", "A+", "Chaklala", 6));
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
        } catch (Exception e) {
            System.out.println("Could not set the look and feel");
        }

        DataStore store = new DataStore();
        if (LOAD_DEMO_DATA) {
            loadDemoData(store);
        }

        MainFrame frame = new MainFrame(store);
        frame.setVisible(true);
    }
}
