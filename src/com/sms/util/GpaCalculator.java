package com.sms.util;

import com.sms.dao.CourseDAO;
import com.sms.dao.EnrollmentDAO;
import com.sms.model.Course;
import com.sms.model.Enrollment;

import java.util.List;

/**
 * Computes a credit-weighted GPA for a student from their enrollments.
 * Kept separate from the model/DAO classes to follow
 * single-responsibility: this class only knows how to do math.
 */
public class GpaCalculator {

    private final EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private final CourseDAO courseDAO = new CourseDAO();

    public double calculate(int studentId) {
        List<Enrollment> enrollments = enrollmentDAO.getByStudentId(studentId);

        double totalPoints = 0.0;
        int totalCredits = 0;

        for (Enrollment e : enrollments) {
            if (e.getLetterGrade() == null) continue; // ungraded courses don't count yet
            Course course = courseDAO.getById(e.getCourseId());
            if (course == null) continue;

            totalPoints += e.toGradePoint() * course.getCredits();
            totalCredits += course.getCredits();
        }

        if (totalCredits == 0) return 0.0;
        return Math.round((totalPoints / totalCredits) * 100.0) / 100.0;
    }
}
