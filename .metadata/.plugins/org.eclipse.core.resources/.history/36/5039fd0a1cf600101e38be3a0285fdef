package databaseoperation;

import java.sql.*;
import database.DBConnection;
import model.Student;

public class StudentOperation {

    // CREATE
    public void addStudent(Student s) {
        String sql = "INSERT INTO students (roll_no, name, subject_code, hall_no, seat_no) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, s.getRollNo());
            ps.setString(2, s.getName());
            ps.setString(3, s.getSubjectCode());
            ps.setInt(4, s.getHallNo());
            ps.setInt(5, s.getSeatNo());

            ps.executeUpdate();
            System.out.println("✅ Seat Allocated Successfully");

        } catch (Exception e) {
            System.out.println("❌ Seat Allocation Failed");
        }
    }

    // READ
    public void viewStudents() {
        String sql = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nRollNo\tName\tSubject\tHall\tSeat");
            System.out.println("------------------------------------");

            while (rs.next()) {
                System.out.println(
                    rs.getString("roll_no") + "\t" +
                    rs.getString("name") + "\t" +
                    rs.getString("subject_code") + "\t" +
                    rs.getInt("hall_no") + "\t" +
                    rs.getInt("seat_no")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public void updateSeat(String rollNo, int hall, int seat) {
        String sql = "UPDATE students SET hall_no=?, seat_no=? WHERE roll_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, hall);
            ps.setInt(2, seat);
            ps.setString(3, rollNo);

            int rows = ps.executeUpdate();
            if (rows > 0)
                System.out.println("✅ Seat Updated");
            else
                System.out.println("❌ Roll Number Not Found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void deleteStudent(String rollNo) {
        String sql = "DELETE FROM students WHERE roll_no=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, rollNo);
            ps.executeUpdate();
            System.out.println("✅ Student Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // RESET
    public void resetAll() {
        String sql = "DELETE FROM students";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement()) {

            st.executeUpdate(sql);
            System.out.println("✅ All Data Reset");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
