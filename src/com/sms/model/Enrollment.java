package com.sms.model;

/**
 * Represents the many-to-many relationship between Student and Course,
 * enriched with a letter grade. This is the "join" entity in the schema.
 */
public class Enrollment {

    private int id;
    private int studentId;
    private int courseId;
    private String semester;
    private String letterGrade; // e.g. "A", "B+", null if not graded yet

    public Enrollment(int id, int studentId, int courseId, String semester, String letterGrade) {
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.semester = semester;
        this.letterGrade = letterGrade;
    }

    public Enrollment(int studentId, int courseId, String semester) {
        this(0, studentId, courseId, semester, null);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getLetterGrade() {
        return letterGrade;
    }

    public void setLetterGrade(String letterGrade) {
        this.letterGrade = letterGrade;
    }

    /**
     * Converts a letter grade to a 4.0-scale grade point.
     * Used by GpaCalculator to compute a student's GPA.
     */
    public double toGradePoint() {
        if (letterGrade == null) return 0.0;
        switch (letterGrade.toUpperCase()) {
            case "A":  return 4.0;
            case "A-": return 3.7;
            case "B+": return 3.3;
            case "B":  return 3.0;
            case "B-": return 2.7;
            case "C+": return 2.3;
            case "C":  return 2.0;
            case "C-": return 1.7;
            case "D":  return 1.0;
            case "F":  return 0.0;
            default:   return 0.0;
        }
    }

    @Override
    public String toString() {
        return String.format("Enrollment[id=%d, studentId=%d, courseId=%d, semester=%s, grade=%s]",
                id, studentId, courseId, semester, letterGrade == null ? "N/A" : letterGrade);
    }
}
