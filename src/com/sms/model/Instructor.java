package com.sms.model;

/**
 * Another subclass of Person. Having two subclasses (Student, Instructor)
 * that both override getDetails() shows POLYMORPHISM clearly: the same
 * method call behaves differently depending on the actual object type.
 */
public class Instructor extends Person {

    private String department;

    public Instructor(int id, String name, String email, String phone, String department) {
        super(id, name, email, phone);
        this.department = department;
    }

    @Override
    public String getDetails() {
        return String.format("Instructor[id=%d, name=%s, department=%s, email=%s]",
                getId(), getName(), department, getEmail());
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
}
