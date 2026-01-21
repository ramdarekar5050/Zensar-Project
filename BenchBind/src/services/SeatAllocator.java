package services;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import database.DBConnection;

public class SeatAllocator {

    private static final int MAX_SEATS = 30;

    public static int[] allocateSeat(String subjectCode) {

        int hall;
        int seat;

        try (Connection con = DBConnection.getConnection()) {

            // Check if subject already has a hall
            String sql =
                "SELECT hall_no, COUNT(*) AS total " +
                "FROM students WHERE subject_code=? GROUP BY hall_no";

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, subjectCode);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    hall = rs.getInt("hall_no");
                    seat = rs.getInt("total") + 1;

                    if (seat > MAX_SEATS) {
                        hall = getNextHall(con);
                        seat = 1;
                    }
                    return new int[]{hall, seat};
                }
            }

            // New subject → new hall
            hall = getNextHall(con);
            seat = 1;
            return new int[]{hall, seat};

        } catch (Exception e) {
            e.printStackTrace();
        }

        return new int[]{1, 1};
    }

    private static int getNextHall(Connection con) {

        String sql = "SELECT IFNULL(MAX(hall_no),0)+1 AS next_hall FROM students";

        try (PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("next_hall");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 1;
    }
}
