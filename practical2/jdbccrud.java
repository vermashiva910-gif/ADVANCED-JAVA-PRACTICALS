import java.sql.*;

public class jdbccrud {
    public static void main(String[] args) {
        try {
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel",
                    "root", "root"
            );

            Statement st = con.createStatement();

            st.executeUpdate("INSERT INTO booking VALUES (106,'rishabh','NORMAL SUITE','BOOKED')");
            System.out.println("Record Inserted");

            ResultSet rs = st.executeQuery("SELECT * FROM booking");

            while (rs.next()) {
                System.out.println(
                        rs.getInt(1) + " " +
                                rs.getString(2) + " " +
                                rs.getString(3) + " " +
                                rs.getString(4)
                );
            }

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE booking SET status=? WHERE booking_id=?"
            );
            ps.setString(1, "CHECKED IN");
            ps.setInt(2, 106);
            ps.executeUpdate();
            System.out.println("Record Updated");

            ps = con.prepareStatement(
                    "DELETE FROM booking WHERE booking_id=?"
            );
            ps.setInt(1, 106);
            ps.executeUpdate();
            System.out.println("Record Deleted");

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}