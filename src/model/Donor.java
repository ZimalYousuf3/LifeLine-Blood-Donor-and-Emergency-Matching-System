package model;

import structures.MyLinkedList;

public class Donor {
    public int id;
    public String name;
    public String phone;
    public String bloodGroup;
    public String area;
    public int distance;
    public MyLinkedList history;

    public Donor(int id, String name, String phone, String bloodGroup, String area, int distance) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.bloodGroup = bloodGroup;
        this.area = area;
        this.distance = distance;
        this.history = new MyLinkedList();
    }
}
