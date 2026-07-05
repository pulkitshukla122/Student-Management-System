package com.sms.model;

/**
 * Represents a course that students can enroll in.
 * Fields are private (ENCAPSULATION) and only reachable via getters/setters.
 */
public class Course {

    private int id;
    private String courseCode;
    private String courseName;
    private int credits;
    private String instructorName;

    public Course(int id, String courseCode, String courseName, int credits, String instructorName) {
        this.id = id;
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.instructorName = instructorName;
    }

    public Course(String courseCode, String courseName, int credits, String instructorName) {
        this(0, courseCode, courseName, credits, instructorName);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        if (credits <= 0) {
            throw new IllegalArgumentException("Credits must be positive.");
        }
        this.credits = credits;
    }

    public String getInstructorName() {
        return instructorName;
    }

    public void setInstructorName(String instructorName) {
        this.instructorName = instructorName;
    }

    @Override
    public String toString() {
        return String.format("Course[id=%d, code=%s, name=%s, credits=%d, instructor=%s]",
                id, courseCode, courseName, credits, instructorName);
    }
}
