package model;

public class Request {
    public int id;
    public String patient;
    public String bloodGroup;
    public String hospital;
    public int urgency;
    public boolean served;

    public Request(int id, String patient, String bloodGroup, String hospital, int urgency) {
        this.id = id;
        this.patient = patient;
        this.bloodGroup = bloodGroup;
        this.hospital = hospital;
        this.urgency = urgency;
    }
}