package org.example;

public class Customer {
    private int id;
    private String name;
    private String email;
    private String city;

    public Customer(int id, String name, String email, String city) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.city = city;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getCity() { return city; }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + email + " | " + city;
    }
}
