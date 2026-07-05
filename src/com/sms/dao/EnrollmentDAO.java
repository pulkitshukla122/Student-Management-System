package com.sms.dao;

import com.sms.model.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages the enrollments table (the join between students and courses)
 * and the grades attached to each enrollment.
 */
public class EnrollmentDAO implements CrudOperations<Enrollment> {

    @Override
    public Enrollment create(Enrollment e) {
        String sql = "INSERT INTO enrollments (student_id, course_id, semester, letter_grade) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setString(3, e.getSemester());
            ps.setString(4, e.getLetterGrade());
            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) e.setId(keys.getInt(1));
            }
            return e;
        } catch (SQLException ex) {
            throw new RuntimeException("Error creating enrollment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public Enrollment getById(int id) {
        String sql = "SELECT * FROM enrollments WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
            return null;
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching enrollment: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Enrollment> getAll() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments ORDER BY id";
        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching enrollments: " + e.getMessage(), e);
        }
        return list;
    }

    @Override
    public boolean update(Enrollment e) {
        String sql = "UPDATE enrollments SET student_id=?, course_id=?, semester=?, letter_grade=? WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, e.getStudentId());
            ps.setInt(2, e.getCourseId());
            ps.setString(3, e.getSemester());
            ps.setString(4, e.getLetterGrade());
            ps.setInt(5, e.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new RuntimeException("Error updating enrollment: " + ex.getMessage(), ex);
        }
    }

    @Override
    public boolean delete(int id) {
        String sql = "DELETE FROM enrollments WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error deleting enrollment: " + e.getMessage(), e);
        }
    }

    /** Sets/updates the letter grade for a specific enrollment. */
    public boolean assignGrade(int enrollmentId, String letterGrade) {
        String sql = "UPDATE enrollments SET letter_grade = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, letterGrade);
            ps.setInt(2, enrollmentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Error assigning grade: " + e.getMessage(), e);
        }
    }

    /** Returns every enrollment for one student - used to compute GPA and print a transcript. */
    public List<Enrollment> getByStudentId(int studentId) {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollments WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error fetching enrollments for student: " + e.getMessage(), e);
        }
        return list;
    }

    /**
     * Joins enrollments -> students -> courses to produce a
     * human-readable transcript line for every enrollment of a student.
     */
    public List<String> getTranscript(int studentId) {
        List<String> lines = new ArrayList<>();
        String sql = "SELECT c.course_code, c.course_name, c.credits, e.semester, e.letter_grade " +
                     "FROM enrollments e " +
                     "JOIN courses c ON e.course_id = c.id " +
                     "WHERE e.student_id = ? " +
                     "ORDER BY e.semester";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lines.add(String.format("%-8s %-25s %d cr  %-10s Grade: %s",
                            rs.getString("course_code"),
                            rs.getString("course_name"),
                            rs.getInt("credits"),
                            rs.getString("semester"),
                            rs.getString("letter_grade") == null ? "N/A" : rs.getString("letter_grade")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error building transcript: " + e.getMessage(), e);
        }
        return lines;
    }

    private Enrollment mapRow(ResultSet rs) throws SQLException {
        return new Enrollment(
                rs.getInt("id"),
                rs.getInt("student_id"),
                rs.getInt("course_id"),
                rs.getString("semester"),
                rs.getString("letter_grade")
        );
    }
}
