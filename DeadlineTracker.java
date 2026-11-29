import javax.swing.*;
import java.awt.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
 
public class DeadlineTracker {
 
    // The file where deadlines are saved (it appears in the folder you run the program from)
    static Path saveFile = Path.of("deadlines.txt");
 
    public static void main(String[] args) {
        // The window
        JFrame window = new JFrame("Deadline Tracker");
        window.setSize(400, 330);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // quit the program when the window closes//
        window.setLayout(new FlowLayout());              // place items left to right, wrapping//
 
        // The parts inside the window
        JLabel taskLabel = new JLabel("Task:");
        JTextField taskInput = new JTextField(20);
        JLabel dateLabel = new JLabel("Due (YYYY-MM-DD):");
        JTextField dateInput = new JTextField(10);
        JButton addButton = new JButton("Add");
        JLabel deleteLabel = new JLabel("Number to delete:");
        JTextField deleteInput = new JTextField(4);
        JButton deleteButton = new JButton("Delete");
        JTextArea output = new JTextArea(10, 30);              // 10 rows, 30 columns//
        output.setEditable(false);                     // the user can read it but not type in it//
 
        ArrayList<String> deadlines = new ArrayList<>();       // every deadline goes in this list//
 
        // Load the deadlines saved last time, if the file exists
        try {
            if (Files.exists(saveFile)) {
                deadlines.addAll(Files.readAllLines(saveFile));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(window, "Could not load saved deadlines.");
        }
        update(deadlines, output);
 
        // What happens when "Add" is clicked
        addButton.addActionListener(event -> {
            String task = taskInput.getText();
            String date = dateInput.getText();
            try {
                LocalDate.parse(date);            // checks that the date is real//
                deadlines.add(date + "   " + task);      // date first, so sorting puts the soonest first//
                update(deadlines, output);
                taskInput.setText("");              // clear the boxes for the next entry//
                dateInput.setText("");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(window, "Please type the date like 2026-12-05.");
            }
        });
 
        // 3b. What happens when "Delete" is clicked
        deleteButton.addActionListener(event -> {
            try {
                int number = Integer.parseInt(deleteInput.getText());
                deadlines.remove(number - 1);                  // the list starts counting at 0, the screen at 1
                update(deadlines, output);
                deleteInput.setText("");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(window, "Please type a number from the list.");
            }
        });
 
        // Put the parts in the window and show it
        window.add(taskLabel);
        window.add(taskInput);
        window.add(dateLabel);
        window.add(dateInput);
        window.add(addButton);
        window.add(new JScrollPane(output));                   // scroll bars if the text gets long //
        window.add(deleteLabel);
        window.add(deleteInput);
        window.add(deleteButton);
        window.setVisible(true);
    }
 
    // Sort the list, show it with numbers, and save it to the file
    static void update(ArrayList<String> deadlines, JTextArea output) {
        Collections.sort(deadlines);
 
        output.setText("");
        for (int i = 0; i < deadlines.size(); i++) {
            output.append((i + 1) + ". " + deadlines.get(i) + "\n");
        }
 
        try {
            Files.write(saveFile, deadlines);
        } catch (Exception e) {
            output.append("\n(Could not save to deadlines.txt)");
        }
    }
}