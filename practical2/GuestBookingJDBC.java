import javax.swing.*;
import java.sql.*;

public class GuestBookingJDBC {

    static Connection con;

    public static void main(String[] args) {

        JFrame f = new JFrame("GUEST BOOKING");
        f.setLayout(null);

        JLabel title = new JLabel("GUEST BOOKING");
        title.setBounds(180, 20, 150, 30);
        f.add(title);

        JLabel bookingId = new JLabel("BOOKING ID:");
        bookingId.setBounds(50, 70, 100, 25);
        f.add(bookingId);

        JTextField t1 = new JTextField();
        t1.setBounds(160, 70, 150, 25);
        f.add(t1);

        JButton search = new JButton("SEARCH");
        search.setBounds(330, 70, 100, 25);
        f.add(search);

        JLabel guestName = new JLabel("GUEST NAME:");
        guestName.setBounds(50, 120, 100, 25);
        f.add(guestName);

        JTextField t2 = new JTextField();
        t2.setBounds(160, 120, 150, 25);
        f.add(t2);

        JLabel roomType = new JLabel("ROOM TYPE:");
        roomType.setBounds(50, 170, 100, 25);
        f.add(roomType);

        String[] types = {
                "NORMAL SUITE",
                "DELUXE SUITE",
                "LUXURY SUITE"
        };

        JComboBox<String> cb = new JComboBox<>(types);
        cb.setBounds(160, 170, 150, 25);
        f.add(cb);

        JLabel status = new JLabel("STATUS: BOOKED");
        status.setBounds(50, 220, 200, 25);
        f.add(status);

        JLabel stay = new JLabel("STAY DAYS: 1");
        stay.setBounds(260, 220, 150, 25);
        f.add(stay);

        JButton chkout = new JButton("CHECKOUT");
        chkout.setBounds(50, 280, 120, 35);
        f.add(chkout);

        JButton chkin = new JButton("CHECK IN");
        chkin.setBounds(190, 280, 120, 35);
        f.add(chkin);

        JButton exstay = new JButton("EXTEND STAY");
        exstay.setBounds(330, 280, 120, 35);
        f.add(exstay);

        f.setSize(550, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        try {
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/hotel",
                    "root",
                    "root"
            );

            JOptionPane.showMessageDialog(f, "Database Connected");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(f, e.toString());
            return;
        }

        search.addActionListener(e -> {
            try {
                int id = Integer.parseInt(t1.getText().trim());

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(
                        "SELECT * FROM booking WHERE booking_id=" + id
                );

                if (rs.next()) {
                    t2.setText(rs.getString("guest_name"));
                    cb.setSelectedItem(rs.getString("room_type"));
                    status.setText("STATUS: " + rs.getString("status"));
                    stay.setText("STAY DAYS: " + rs.getInt("stay_days"));
                } else {
                    JOptionPane.showMessageDialog(f, "Booking Not Found");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, ex.toString());
            }
        });

        chkin.addActionListener(e -> {
            updateStatus(t1.getText(), "CHECKED IN", status, f);
        });

        chkout.addActionListener(e -> {
            updateStatus(t1.getText(), "CHECKED OUT", status, f);
        });

        exstay.addActionListener(e -> {
            try {
                int id = Integer.parseInt(t1.getText().trim());

                PreparedStatement ps = con.prepareStatement(
                        "UPDATE booking SET stay_days = stay_days + 1 WHERE booking_id=?"
                );

                ps.setInt(1, id);

                int result = ps.executeUpdate();

                if (result > 0) {
                    PreparedStatement ps2 = con.prepareStatement(
                            "SELECT stay_days FROM booking WHERE booking_id=?"
                    );

                    ps2.setInt(1, id);
                    ResultSet rs = ps2.executeQuery();

                    if (rs.next()) {
                        stay.setText("STAY DAYS: " + rs.getInt("stay_days"));
                    }

                    JOptionPane.showMessageDialog(f, "Stay Extended");
                } else {
                    JOptionPane.showMessageDialog(f, "Booking Not Found");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(f, ex.toString());
            }
        });
    }

    static void updateStatus(String id, String newStatus,
                             JLabel status, JFrame f) {

        try {
            int bookingId = Integer.parseInt(id.trim());

            PreparedStatement ps = con.prepareStatement(
                    "UPDATE booking SET status=? WHERE booking_id=?"
            );

            ps.setString(1, newStatus);
            ps.setInt(2, bookingId);

            int result = ps.executeUpdate();

            if (result > 0) {
                status.setText("STATUS: " + newStatus);
                JOptionPane.showMessageDialog(f, newStatus);
            } else {
                JOptionPane.showMessageDialog(f, "Booking Not Found");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(f, ex.toString());
        }
    }
}
