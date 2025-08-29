import javax.swing.*;

import com.toedter.calendar.JDateChooser;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.SimpleDateFormat;

public class DateChooserExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Date Chooser Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(null);

        // Create JDateChooser
        JDateChooser dateChooser = new JDateChooser();
        dateChooser.setDateFormatString("dd/MM/yyyy");
        dateChooser.setBounds(100, 50, 200, 30);
        frame.add(dateChooser);

        // Create a button to get the selected date
        JButton btnGetDate = new JButton("Get Date");
        btnGetDate.setBounds(150, 100, 100, 30);
        frame.add(btnGetDate);

        // Label to display the selected date
        JLabel lblDate = new JLabel("Selected Date:");
        lblDate.setBounds(100, 150, 200, 30);
        frame.add(lblDate);

        // Add action listener to the button
        btnGetDate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the selected date from JDateChooser
                java.util.Date selectedDate = dateChooser.getDate();
                if (selectedDate != null) {
                    // Format the date and display it in the label
                    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
                    String formattedDate = dateFormat.format(selectedDate);
                    lblDate.setText("Selected Date: " + formattedDate);
                } else {
                    lblDate.setText("No date selected");
                }
            }
        });

        frame.setVisible(true);
    }
}
