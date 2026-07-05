package com.sms.model;

/**
 * Abstract base class representing any person in the system.
 * Demonstrates ENCAPSULATION (private fields with getters/setters)
 * and ABSTRACTION (abstract method forces subclasses to define behavior).
 */
public abstract class Person {

    private int id;
    private String name;
    private String email;
    private String phone;

    public Person(int id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    // Abstract method - every subclass MUST implement its own version.
    // This is the hook for POLYMORPHISM: calling getDetails() on a
    // Person reference will run the correct subclass implementation.
    public abstract String getDetails();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return getDetails();
    }
}
