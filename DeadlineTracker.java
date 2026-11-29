
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;

public class DeadlineTracker {

    public static void main(String[] args) {
        // The window
        JFrame window = new JFrame("Deadline Tracker");
        window.setSize(400, 300);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // quit the program when the window closes
        window.setLayout(new FlowLayout());             // place items left to right, wrapping

        // he parts inside the window
        JLabel taskLabel = new JLabel("Task:");
        JTextField taskInput = new JTextField(20);
        JLabel dateLabel = new JLabel("Due (YYYY-MM-DD):");
        JTextField dateInput = new JTextField(10);
        JButton button = new JButton("Add");
        JTextArea output = new JTextArea(10, 30);           // 10 rows, 30 columns
        output.setEditable(false);                   // the user can read it but not type in it
        ArrayList<String> deadlines = new ArrayList<>();       // every deadline goes in this list

        // What happens when the button is clicked
        button.addActionListener(event -> {
            String task = taskInput.getText();
            String date = dateInput.getText();
            try {
                LocalDate.parse(date);                 // checks that the date is real
                deadlines.add(date + "   " + task);         // date first, so sorting puts the soonest first
                Collections.sort(deadlines);

                output.setText("");                  // clear the box, then show the sorted list
                for (String d : deadlines) {
                    output.append(d + "\n");
                }

                taskInput.setText("");                       // clear the boxes for the next entry
                dateInput.setText("");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(window, "Please type the date like 2026-12-05.");
            }
        });

        // Put the parts in the window and show it
        window.add(taskLabel);
        window.add(taskInput);
        window.add(dateLabel);
        window.add(dateInput);
        window.add(button);
        window.setVisible(true);
        window.add(new JScrollPane(output));                   // scroll bars if the text gets long
    }
}