import javax.swing.*;
import java.awt.*;

public class guest_booking {
    public static void main(String[] args) {

        JFrame f = new JFrame("GUEST BOOKING");
        f.setLayout(null);

        JLabel title = new JLabel("GUEST BOOKING");
        title.setBounds(180, 20, 150, 30);
        title.setBackground(Color.CYAN);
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
        search.setBackground(Color.BLUE);

        JLabel guestName = new JLabel("GUEST NAME:");
        guestName.setBounds(50, 120, 100, 25);
        f.add(guestName);

        JTextField t2 = new JTextField();
        t2.setBounds(160, 120, 150, 25);
        f.add(t2);

        String[] types = {"NORMAL SUITE", "DELUXE SUITE", "LUXURY SUITE"};

        JLabel roomType = new JLabel("ROOM TYPE:");
        roomType.setBounds(50, 170, 100, 25);
        f.add(roomType);

        JComboBox<String> cb = new JComboBox<>(types);
        cb.setBounds(160, 170, 150, 25);
        f.add(cb);

        JLabel status = new JLabel("STATUS: BOOKED");
        status.setBounds(50, 220, 150, 25);
        f.add(status);

        JButton chkout = new JButton("CHECKOUT");
        chkout.setBounds(50, 280, 120, 35);
        chkout.setBackground(Color.RED);
        f.add(chkout);

        JButton chkin = new JButton("CHECK IN");
        chkin.setBounds(190, 280, 120, 35);
        chkin.setBackground(Color.CYAN);
        f.add(chkin);

        JButton exstay = new JButton("EXTEND STAY");
        exstay.setBounds(330, 280, 120, 35);
        exstay.setBackground(Color.ORANGE);
        f.add(exstay);

        f.setSize(550, 400);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);

        chkin.addActionListener(e -> {
            status.setText("STATUS: CHECKED IN");
            JOptionPane.showMessageDialog(f, "GUEST CHECKED IN");
        });

        chkout.addActionListener(e -> {
            status.setText("STATUS: CHECKED OUT");
            JOptionPane.showMessageDialog(f, "GUEST CHECKED OUT");
        });

        exstay.addActionListener(e -> {
            status.setText("STATUS: STAY EXTENDED");
            JOptionPane.showMessageDialog(f, "GUEST STAY EXTENDED");
        });

        search.addActionListener(e -> {
            JOptionPane.showMessageDialog(f, "GUEST DETAILS FOUND");
        });
    }
}