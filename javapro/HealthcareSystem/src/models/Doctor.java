package models;

public class Doctor {
    private int id;
    private String name, specialization, contact, availability;
    private int experience;

    public Doctor(int id, String name, String specialization, int experience, String contact, String availability) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.contact = contact;
        this.availability = availability;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public int getExperience() { return experience; }
    public String getContact() { return contact; }
    public String getAvailability() { return availability; }
}