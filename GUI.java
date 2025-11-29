import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GUI {
    private RailwaySystem system;

    public GUI() {
        system = new RailwaySystem();

        JFrame frame = new JFrame("Railway Waiting Queue Management");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 1));

        JButton bookBtn = new JButton("Book Ticket");
        JButton cancelBtn = new JButton("Cancel Ticket");
        JButton showConfirmedBtn = new JButton("Show Confirmed Passengers");
        JButton showWaitingBtn = new JButton("Show Waiting List");
        JButton exitBtn = new JButton("Exit");

        frame.add(bookBtn);
        frame.add(cancelBtn);
        frame.add(showConfirmedBtn);
        frame.add(showWaitingBtn);
        frame.add(exitBtn);

        bookBtn.addActionListener(e -> {
            JTextField name = new JTextField();
            JTextField age = new JTextField();
            JTextField gender = new JTextField();
            JTextField contact = new JTextField();
            Object[] fields = {
                    "Name:", name,
                    "Age:", age,
                    "Gender:", gender,
                    "Contact:", contact
            };

            int option = JOptionPane.showConfirmDialog(null, fields, "Enter Passenger Details", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    Passenger p = new Passenger(
                            name.getText(),
                            Integer.parseInt(age.getText()),
                            gender.getText(),
                            contact.getText(),
                            "Pending"
                    );
                    boolean confirmed = system.bookPassenger(p);
                    JOptionPane.showMessageDialog(null, confirmed ?
                            "Ticket Confirmed!" : "Added to Waiting List.");
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input. Try again.");
                }
            }
        });

        cancelBtn.addActionListener(e -> {
            String name = JOptionPane.showInputDialog("Enter passenger name to cancel:");
            boolean result = system.cancelPassenger(name);
            JOptionPane.showMessageDialog(null, result ? "Ticket Cancelled." : "Passenger not found.");
        });

        showConfirmedBtn.addActionListener(e -> {
            java.util.List<Passenger> list = system.getConfirmedPassengers();
            StringBuilder sb = new StringBuilder("Confirmed Passengers:\n");
            for (Passenger p : list) {
                sb.append(p).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        });

        showWaitingBtn.addActionListener(e -> {
            java.util.List<Passenger> list = system.getWaitingList();
            StringBuilder sb = new StringBuilder("Waiting List:\n");
            for (Passenger p : list) {
                sb.append(p).append("\n");
            }
            JOptionPane.showMessageDialog(null, sb.toString());
        });

        exitBtn.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }
}
